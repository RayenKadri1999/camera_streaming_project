package org.example.camera.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class FrameProducer {

    private final KafkaTemplate<String, byte[]> kafkaTemplate;

    @Autowired
    public FrameProducer(KafkaTemplate<String, byte[]> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendFrame(byte[] frameBytes) {
        kafkaTemplate.send("webcam-frames", frameBytes);
    }
}
