import { useState } from "react";
import "./App.css";

export default function App() {
  const [file, setFile] = useState(null);
  const [loading, setLoading] = useState(false);
  const [result, setResult] = useState(null);
  const [error, setError] = useState("");

  const handleUpload = async () => {
    if (!file) {
      setError("Please select an audio file first.");
      return;
    }

    setError("");
    setResult(null);
    setLoading(true);

    try {
      const formData = new FormData();
      formData.append("file", file);

      const res = await fetch("http://localhost:8080/api/transcribe", {
        method: "POST",
        body: formData,
      });

      const data = await res.json();

      if (!res.ok || data.success === false) {
        throw new Error(data.error || "Transcription failed.");
      }

      setResult(data);
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div style={{ maxWidth: "700px", margin: "40px auto", fontFamily: "Arial" }}>
      <h1>🎙️ Audio Transcriber</h1>
      <p>Upload an audio file and get transcription using Whisper GPU.</p>

      <input
        type="file"
        accept="audio/*"
        onChange={(e) => setFile(e.target.files[0])}
      />

      <br />
      <br />

      <button onClick={handleUpload} disabled={loading}>
        {loading ? "Transcribing..." : "Upload & Transcribe"}
      </button>

      {error && (
        <p style={{ color: "red", marginTop: "20px" }}>
          ❌ {error}
        </p>
      )}

      {result && (
        <div style={{ marginTop: "30px" }}>
          <h3>✅ Result</h3>
          <p><b>File:</b> {result.fileName}</p>
          <p><b>Time Taken:</b> {result.timeTakenMs} ms</p>

          <h3>📝 Transcription:</h3>
          <textarea
            value={result.text}
            readOnly
            rows={10}
            style={{ width: "100%", padding: "10px" }}
          />
        </div>
      )}
    </div>
  );
}
