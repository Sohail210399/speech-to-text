package com.example.stt;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.BinaryMessage;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.BinaryWebSocketHandler;

import java.util.Map;

@Component
public class TranscribeSocketHandler extends BinaryWebSocketHandler {

    private final WhisperClient whisper;
    private final ObjectMapper mapper = new ObjectMapper();

    public TranscribeSocketHandler(WhisperClient whisper) {
        this.whisper = whisper;
    }

    @Override
    protected void handleBinaryMessage(WebSocketSession session, BinaryMessage message) throws Exception {
        byte[] audio = new byte[message.getPayloadLength()];
        message.getPayload().get(audio);

        Map<String, Object> result;
        try {
            result = whisper.transcribe(audio);
        } catch (Exception e) {
            result = Map.of("text", "", "error", "transcription failed");
        }
        session.sendMessage(new TextMessage(mapper.writeValueAsString(result)));
    }
}
