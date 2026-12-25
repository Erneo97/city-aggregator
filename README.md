
# Przed uruchomieniem projektu

## 1. Dostęp do API zewnętrznych

Do pełnego działania aplikacji potrzebujesz własnych kont w zewnętrznych portalach. Odpowiednio względem serwisów:

- information-service: [Geoname](https://www.geonames.org/)
- weather-service: [infoplaza.com](https://platform.infoplaza.com/docs/introduction)

Po utworzeniu w nich kont utwórzy plik `.env` w głównym katalogu projektu ze zmiennymi:
**INFOPLAZA_API_KEY** = klucz_api_utworzony_na_swoim_konicie
**GEONAME_API_USERNAME** = własna_nazwa_użytkownika

**UWAGA:** Zmienne <ins>są niezbędne</ins> do korzystania z API tych platform a tym samym do pełnej funkcjonalności tej aplikacji.

## 2. Niezbędne narzędzia

Coś o java wersji itp.


# Struktura aplikacji



TODO: wkleić schemat

# Uruchomienie aplikacji

Docker compose 
`docker compose up --build`
