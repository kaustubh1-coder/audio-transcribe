package com.audio.transcribe;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@CrossOrigin(origins = "http://localhost:5173")   // ✅ IMPORTANT
@RestController
@RequestMapping("/api/transcribe")
public class TranscriptionController {

    private final WhisperService whisperService;

    public TranscriptionController(WhisperService whisperService) {
        this.whisperService = whisperService;
    }

    @PostMapping
    public ResponseEntity<TranscriptionResult> transcribe(@RequestParam("file") MultipartFile file) {

        long start = System.currentTimeMillis();

        String fileName = file.getOriginalFilename() == null ? "audio" : file.getOriginalFilename();

        // keep original extension for ffmpeg compatibility
        String ext = ".wav";
        if (fileName.contains(".")) {
            ext = fileName.substring(fileName.lastIndexOf("."));
        }

        File tempFile = null;

        try {
            tempFile = File.createTempFile("audio-", ext);
            file.transferTo(tempFile);

            String text = whisperService.transcribe(tempFile);
            long ms = System.currentTimeMillis() - start;

            return ResponseEntity.ok(TranscriptionResult.ok(fileName, text, ms));

        } catch (Exception e) {
            long ms = System.currentTimeMillis() - start;
            return ResponseEntity.internalServerError()
                    .body(TranscriptionResult.fail(fileName, e.getMessage(), ms));

        } finally {
            if (tempFile != null && tempFile.exists()) {
                tempFile.delete();
            }
        }
    }
}
