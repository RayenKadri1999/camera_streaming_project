package org.example.camera.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.camera.producer.FrameProducer;
import org.example.camera.service.FrameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
@RequiredArgsConstructor
public class FrameServiceImpl implements FrameService {

    private final FrameProducer producer;



    @Override
    public void processFrame(MultipartFile frame) {
        try {
            byte[] bytes = frame.getBytes();
            producer.sendFrame(bytes);
        } catch (IOException e) {
            throw new RuntimeException("Failed to process frame", e);
        }
    }
}