package ua.duikt.kpz.camera.dto;

import java.util.List;

/** Інформація про камеру; назви полів збігаються з JSON зовнішнього сервісу. */
public record CameraInfoDto(
        Integer id,
        String device_type,
        String status,
        List<String> features,
        Location location
) {
    /** Вкладений об'єкт location: кімната і поверх. */
    public record Location(String room, Integer floor) {
    }
}
