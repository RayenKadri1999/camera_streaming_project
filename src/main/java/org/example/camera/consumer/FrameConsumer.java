package org.example.camera.consumer;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import java.util.Base64;

@Component
@RequiredArgsConstructor
public class FrameConsumer {

    private final SimpMessagingTemplate messagingTemplate;

    @KafkaListener(topics = "webcam-frames", groupId = "webcam-group")
    public void consume(byte[] frameBytes) {
        String base64 = Base64.getEncoder().encodeToString(frameBytes);
        messagingTemplate.convertAndSend("/topic/frames", base64);
    }
}
