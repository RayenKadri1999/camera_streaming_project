package org.example.camera.service;

import org.springframework.web.multipart.MultipartFile;

public interface FrameService {
    void processFrame(MultipartFile frame);
}