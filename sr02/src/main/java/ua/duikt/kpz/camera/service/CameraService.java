package ua.duikt.kpz.camera.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ua.duikt.kpz.camera.client.CameraClient;
import ua.duikt.kpz.camera.dto.CameraInfoDto;
import ua.duikt.kpz.camera.dto.CameraItemDto;
import ua.duikt.kpz.camera.dto.CameraListDto;
import ua.duikt.kpz.camera.dto.SnapshotDto;
import ua.duikt.kpz.camera.entity.CameraEntity;
import ua.duikt.kpz.camera.repository.CameraRepository;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CameraService {

    private final CameraClient cameraClient;
    private final CameraRepository cameraRepository;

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

    // СР2: список з API -> Entity -> H2 (запис з тим самим ID оновлюється)
    @Transactional
    public List<CameraEntity> importCameras() {
        log.info("Importing cameras from external API");
        CameraListDto response = cameraClient.getCameras();
        if (response == null || response.cameras() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "External API returned no cameras");
        }
        List<CameraEntity> entities = new ArrayList<>();
        for (CameraItemDto dto : response.cameras()) {
            entities.add(toEntity(dto));
        }
        List<CameraEntity> saved = cameraRepository.saveAll(entities);
        log.info("Imported {} cameras, total in database: {}", saved.size(), cameraRepository.count());
        return saved;
    }

    @Transactional(readOnly = true)
    public List<CameraEntity> getSavedCameras() {
        return cameraRepository.findAll();
    }

    @Transactional(readOnly = true)
    public CameraEntity getSavedCamera(Long id) {
        return cameraRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Camera " + id + " not found"));
    }

    @Transactional
    public void deleteSavedCamera(Long id) {
        if (!cameraRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Camera " + id + " not found");
        }
        cameraRepository.deleteById(id);
        log.info("Camera {} deleted", id);
    }

    // location зберігаємо двома стовпцями room і floor
    private CameraEntity toEntity(CameraItemDto dto) {
        CameraEntity entity = new CameraEntity();
        entity.setId(dto.id());
        entity.setName(dto.name());
        entity.setDeviceType(dto.deviceType());
        entity.setStatus(dto.status());
        if (dto.location() != null) {
            entity.setRoom(dto.location().room());
            entity.setFloor(dto.location().floor());
        }
        return entity;
    }
}
