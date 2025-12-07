package org.example.camera.controller;

import lombok.RequiredArgsConstructor;
import org.example.camera.service.FrameService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class FrameController {

    private final FrameService frameService;

    @PostMapping("/frame")
    public ResponseEntity<Void> receiveFrame(@RequestParam("frame") MultipartFile frame) {
        frameService.processFrame(frame);
        return ResponseEntity.ok().build();
    }
}

