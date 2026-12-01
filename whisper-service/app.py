import os
import tempfile

from fastapi import FastAPI, File, UploadFile
from faster_whisper import WhisperModel

MODEL_SIZE = os.getenv("MODEL_SIZE", "small")
PROMPT = "Hello, my name is Sohail. Mera naam Sohail hai. Aap kaise ho? I am fine, mujhe kaam hai."

model = WhisperModel(MODEL_SIZE, device="cpu", compute_type="int8")
app = FastAPI()


@app.post("/transcribe")
async def transcribe(file: UploadFile = File(...)):
    with tempfile.NamedTemporaryFile(suffix=".webm", delete=False) as f:
        f.write(await file.read())
        path = f.name
    try:
        segments, info = model.transcribe(
            path,
            task="transcribe",
            language="hi",
            beam_size=5,
            vad_filter=True,
            initial_prompt=PROMPT,
            condition_on_previous_text=False,
        )
        text = " ".join(s.text.strip() for s in segments).strip()
    finally:
        os.remove(path)
    return {"text": text, "language": "hi+en"}