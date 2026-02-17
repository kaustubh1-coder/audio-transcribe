package com.audio.transcribe;

import org.springframework.stereotype.Service;

import java.io.File;
import java.nio.charset.StandardCharsets;

@Service
public class WhisperService {

    // ✅ Edit if your path is different
    private static final String PYTHON_EXE =
            "C:\\Users\\HP\\OneDrive\\Desktop\\whisper-gpu\\Scripts\\python.exe";

    private static final String TRANSCRIBE_SCRIPT =
            "C:\\Users\\HP\\OneDrive\\Desktop\\transcribe.py";

    public String transcribe(File audioFile) throws Exception {

        ProcessBuilder pb = new ProcessBuilder(
                PYTHON_EXE,
                TRANSCRIBE_SCRIPT,
                audioFile.getAbsolutePath()
        );

        pb.redirectErrorStream(true);

        Process process = pb.start();
        String output = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8);

        int exitCode = process.waitFor();
        if (exitCode != 0) {
            throw new RuntimeException(output);
        }

        return output.trim();
    }
}
