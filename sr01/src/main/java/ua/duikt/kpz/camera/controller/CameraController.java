package ua.duikt.kpz.camera.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ua.duikt.kpz.camera.dto.CameraInfoDto;
import ua.duikt.kpz.camera.dto.SnapshotDto;
import ua.duikt.kpz.camera.service.CameraService;

import java.util.Base64;

@RestController
@RequestMapping("/api/v1/camera")
@RequiredArgsConstructor
@Tag(name = "Camera")
public class CameraController {

    private final CameraService cameraService;

    @GetMapping("/info")
    public CameraInfoDto info() {
        return cameraService.getCameraInfo();
    }

    // Перший етап (до фінального завдання) — snapshot повертався як JSON з Base64:
    // @PostMapping("/snapshot")
    // public SnapshotDto snapshot() {
    //     return cameraService.captureSnapshot();
    // }

    // Фінальне завдання: декодуємо image з Base64 і повертаємо JPEG
    @PostMapping(
            value = "/snapshot",
            produces = MediaType.IMAGE_JPEG_VALUE
    )
    public ResponseEntity<byte[]> captureSnapshot() {
        SnapshotDto snapshot = cameraService.captureSnapshot();
        byte[] image = Base64.getDecoder().decode(snapshot.image());
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(image);
    }
}
