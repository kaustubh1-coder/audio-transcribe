package com.audio.transcribe;

public class TranscriptionResult {
    public boolean success;
    public String fileName;
    public String text;
    public long timeTakenMs;
    public String error;

    public static TranscriptionResult ok(String fileName, String text, long ms) {
        TranscriptionResult r = new TranscriptionResult();
        r.success = true;
        r.fileName = fileName;
        r.text = text;
        r.timeTakenMs = ms;
        r.error = null;
        return r;
    }

    public static TranscriptionResult fail(String fileName, String error, long ms) {
        TranscriptionResult r = new TranscriptionResult();
        r.success = false;
        r.fileName = fileName;
        r.text = null;
        r.timeTakenMs = ms;
        r.error = error;
        return r;
    }
}
