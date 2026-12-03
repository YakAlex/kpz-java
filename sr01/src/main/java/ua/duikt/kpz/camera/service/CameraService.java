package ua.duikt.kpz.camera.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ua.duikt.kpz.camera.client.CameraClient;
import ua.duikt.kpz.camera.dto.CameraInfoDto;
import ua.duikt.kpz.camera.dto.SnapshotDto;

@Slf4j
@Service
@RequiredArgsConstructor
public class CameraService {

    private final CameraClient cameraClient;

    public CameraInfoDto getCameraInfo() {
        log.info("Getting camera info");
        CameraInfoDto response = cameraClient.getCameraInfo();
        log.info("Camera info received: {}", response);
        return response;
    }

    public SnapshotDto captureSnapshot() {
        log.info("Capturing snapshot");
        SnapshotDto response = cameraClient.captureSnapshot();
        log.info("Snapshot received");
        return response;
    }
}
