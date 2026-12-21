package pl.city.cityagregator.dto;

import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

@Builder
public record MetaData(
        LocalDateTime requestedAt,
        List<String> sources
) {
}
