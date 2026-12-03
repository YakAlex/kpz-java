package ua.duikt.kpz.camera.dto;

import java.util.List;

/** Відповідь зовнішнього сервісу: об'єкт з масивом cameras. */
public record CameraListDto(List<CameraItemDto> cameras) {
}
