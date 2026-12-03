package ua.duikt.kpz.camera.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import ua.duikt.kpz.camera.dto.CameraInfoDto;
import ua.duikt.kpz.camera.dto.CameraListDto;
import ua.duikt.kpz.camera.dto.SnapshotDto;

@FeignClient(name = "camera-client", url = "https://dummyjson.com/c")
public interface CameraClient {

    @GetMapping("/0716-c5cb-4391-afc3")
    CameraInfoDto getCameraInfo();

    @PutMapping("/382a-be11-44ef-8b0c")
    SnapshotDto captureSnapshot();

    // шлях береться з application.properties
    @GetMapping("${camera.api.cameras-path}")
    CameraListDto getCameras();
}
