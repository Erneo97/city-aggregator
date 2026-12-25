# City Aggregator

Zestaw mikroserwisów, który po podaniu nazwy miasta zwraca w jednej odpowiedzi podstawowe dane o mieście i pogodę.

## Szybki start


1. Zmień nazwę pliku `.env.exampe` na `.env` i uzupełnij go stosownymi danymi  
2. W głównym katalogu projektu uruchom:
   ```bash
   docker compose up --build -d
   ```
3. Sprawdź, czy działa:
   ```bash
   curl http://localhost:8080/api/cities/Warszawa
   ```

Serwisy startują w ok. 20–30 sekund, a Elasticsearch i Kibana w ok. 2 minuty.

## Struktura aplikacji

```mermaid
flowchart LR
    K[Klient] -->|:8080| G[gateway-service]
    G --> I[information-service]
    G --> W[weather-service]
    I --> GN[(GeoNames API)]
    W --> IP[(Infoplaza API)]
    G & I & W -.->|logi| L[Logstash]
    L --> E[(Elasticsearch)]
    E --> KB[Kibana]
```

| Moduł                 | Rola                                                                                 |
|-----------------------|--------------------------------------------------------------------------------------|
| `getway-service`      | Jedyny publiczny punkt wejścia, łączy dane z pozostałych serwisów                    |
| `information-service` | Dane o mieście (kraj, populacja, współrzędne) z GeoNames, wyniki trzymane w cache przez 24 godziny |
| `weather-service`     | Bieżąca pogoda i prognoza dzienna z Infoplaza, wyniki trzymane w cache przez 30 minut |
| `common`              | Kod wspólny: wyjątki, ich obsługa i konfiguracja logowania                           |

Katalog gatewaya nazywa się `getway-service`, a jego usługa w Docker Compose to `gateway-service`.

**Technologie:** Java 17, Spring Boot 4, OpenFeign, MapStruct, Lombok, Maven, Docker Compose, ELK 7.16.2.

## Klucze do zewnętrznych API

Potrzebujesz własnych kont w serwisach:

- [GeoNames](https://www.geonames.org/) (information-service)
- [Infoplaza](https://platform.infoplaza.com/docs/introduction) (weather-service)

Skopiuj plik `.env.exmaple` jako `.env` w głównym katalogu projektu i uzupełnij wartości:

```properties
INFOPLAZA_API_KEY=twój_klucz_api
GEONAME_API_USERNAME=twoja_nazwa_użytkownika
```

Obie zmienne są **wymagane**, bez nich Docker Compose się nie uruchomi. Plik `.env` jest w `.gitignore`, nie commituj go.

## Porty

| Port | Usługa              | Dostęp przy uruchomieniu przez Docker Compose |
|------|---------------------|-----------------------------------------------|
| 8080 | gateway-service     | publiczny                                     |
| 8081 | information-service | tylko wewnątrz sieci Dockera                  |
| 8082 | weather-service     | tylko wewnątrz sieci Dockera                  |
| 5601 | Kibana              | tylko z tego komputera                        |
| 9200 | Elasticsearch       | tylko z tego komputera                        |
| 5000 | Logstash (TCP)      | tylko z tego komputera                        |

Przed uruchomieniem porty 8080, 5601, 9200 i 5000 muszą być wolne.

## API

`GET /api/cities/{city}`

```bash
curl http://localhost:8080/api/cities/Warszawa
```

Skrócona odpowiedź:

```json
{
  "cityInformation": {
    "city": "Warsaw",
    "country": "Poland",
    "countryCode": "PL",
    "population": 1702139
  },
  "weather": {
    "currently": { "temperature": 5.0, "humidity": 0.93, "windSpeed": 2.0 },
    "daily": [ { "temperatureHigh": 5.0, "temperatureLow": 3.0, "precipType": "rain" } ]
  },
  "meta": {
    "requestedAt": "2026-12-25T12:01:03.45",
    "sources": ["GeoName", "infoplaza"]
  }
}
```

- **Dokumentacja (Swagger UI):** <http://localhost:8080/api/swagger-ui/index.html>
- **Błędy** mają format `ProblemDetail`. Gdy serwis wewnętrzny lub zewnętrzne API zwróci błąd, gateway odpowiada kodem `502`. Dotyczy to na razie także nieznalezionego miasta.
- **Awaria zewnętrznego API:** information-service i weather-service ponawiają zapytanie (łącznie do 3 prób w ciągu 5 sekund, przy błędach 500 i 503 oraz problemach z połączeniem). Jeśli to nie pomoże, fallback zwraca `503`, a gateway `502`. Po serii błędów circuit breaker na chwilę wstrzymuje zapytania do tego API.
- **Czas:** kontenery działają w UTC, więc `requestedAt` też jest w UTC.

## Logi (ELK)

Logi wszystkich serwisów trafiają w jedno miejsce:

```
serwisy → Logstash → Elasticsearch → Kibana
```

### Przeglądanie logów

1. Otwórz Kibanę: <http://localhost:5601>.
2. Za pierwszym razem wejdź w **Stack Management → Index Patterns** i utwórz wzorzec `spring-logs-*` z polem czasu `@timestamp`.
3. Przejdź do **Discover** i filtruj, np.:
   ```
   service : "weather" and level : "WARN"
   ```

| Pole          | Zawartość                                                               |
|---------------|-------------------------------------------------------------------------|
| `service`     | `city-agregator` (gateway), `city-information` lub `weather`            |
| `level`       | poziom logu: `INFO`, `WARN`, `ERROR`                                    |
| `message`     | treść                                                                   |
| `logger_name` | klasa, z której pochodzi wpis                                           |

### Konfiguracja

- `common/src/main/resources/logback-spring.xml`: wysyłanie logów. Działa tylko z profilem `elk`, który włącza Docker Compose. Bez niego logi idą wyłącznie na konsolę.
- `logstash/logstash.conf`: odbiór logów i zapis do indeksu `spring-logs-RRRR.MM.DD`.
- Adres Logstasha ustawia zmienna `LOGSTASH_DESTINATION` (domyślnie `localhost:5000`).

**Uwaga:** Elasticsearch i Kibana działają bez hasła. Ta konfiguracja nadaje się tylko do pracy lokalnej.

## Przydatne komendy

```bash
docker compose up --build -d gateway-service         # same serwisy, bez ELK (mniej pamięci)
docker compose ps                                    # stan kontenerów
docker compose logs -f weather-service               # logi jednego serwisu
docker compose stop kibana logstash elasticsearch    # wyłącz samo ELK
docker compose down                                  # zatrzymaj wszystko
docker compose down -v                               # jw. i usuń zapisane logi
```

## Uruchamianie bez Dockera

Potrzebujesz JDK 17 lub nowszego. Mavena nie trzeba instalować, projekt ma Maven Wrapper (w PowerShell i CMD używaj `.\mvnw.cmd` zamiast `./mvnw`).

```bash
./mvnw clean package
```

Następnie uruchom każdy serwis w osobnym terminalu, z głównego katalogu projektu:

```bash
java -jar information-service/target/city-information-0.0.1-SNAPSHOT.jar
java -jar weather-service/target/weather-service-0.0.1-SNAPSHOT.jar
java -jar getway-service/target/getway-service-0.0.1-SNAPSHOT.jar
```

Testy: `./mvnw test` (wymagają uzupełnionego pliku `.env`).
