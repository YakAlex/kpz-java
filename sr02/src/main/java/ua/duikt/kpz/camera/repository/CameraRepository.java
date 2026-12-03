package ua.duikt.kpz.camera.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.duikt.kpz.camera.entity.CameraEntity;

public interface CameraRepository extends JpaRepository<CameraEntity, Long> {
}
