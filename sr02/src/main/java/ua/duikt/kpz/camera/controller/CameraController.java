package ua.duikt.kpz.camera.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ua.duikt.kpz.camera.dto.CameraInfoDto;
import ua.duikt.kpz.camera.dto.SnapshotDto;
import ua.duikt.kpz.camera.entity.CameraEntity;
import ua.duikt.kpz.camera.service.CameraService;

import java.util.Base64;
import java.util.List;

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

    // СР2: імпорт із зовнішнього API в H2
    @PostMapping("/import")
    public List<CameraEntity> importCameras() {
        return cameraService.importCameras();
    }

    @GetMapping("/saved")
    public List<CameraEntity> savedCameras() {
        return cameraService.getSavedCameras();
    }

    @GetMapping("/saved/{id}")
    public CameraEntity savedCamera(@PathVariable Long id) {
        return cameraService.getSavedCamera(id);
    }

    @DeleteMapping("/saved/{id}")
    public ResponseEntity<Void> deleteSavedCamera(@PathVariable Long id) {
        cameraService.deleteSavedCamera(id);
        return ResponseEntity.noContent().build();
    }
}
