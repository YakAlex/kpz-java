package ua.duikt.kpz.camera.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/** Одна камера зі списку зовнішнього сервісу. */
public record CameraItemDto(
        Long id,
        String name,
        @JsonProperty("device_type") String deviceType,
        String status,
        CameraInfoDto.Location location
) {
}
