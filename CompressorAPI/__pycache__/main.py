import os
import shutil
import uuid
from database import messages
from fastapi import FastAPI, UploadFile, File, Form
from fastapi.responses import FileResponse
from fastapi.staticfiles import StaticFiles

app = FastAPI()

app.mount(
    "/uploads",
    StaticFiles(directory="uploads"),
    name="uploads"
)

UPLOAD_FOLDER = "uploads"

os.makedirs(
    UPLOAD_FOLDER,
    exist_ok=True
)


@app.get("/")
def root():

    return {
        "message": "Welcome to Compression API"
    }


@app.get("/health")
def health():

    return {
        "status": "running"
    }


@app.post("/send-image")
async def send_image(
    sender: str = Form(...),
    receiver: str = Form(...),
    caption: str = Form(...),
    image: UploadFile = File(...)
):

    extension = os.path.splitext(
        image.filename
    )[1]

    unique_name = (
        str(uuid.uuid4())
        + extension
    )

    image_path = os.path.join(
        UPLOAD_FOLDER,
        unique_name
    )

    with open(image_path, "wb") as buffer:

        shutil.copyfileobj(
            image.file,
            buffer
        )

    message = {
        "id": str(uuid.uuid4()),
        "sender": sender,
        "receiver": receiver,
        "caption": caption,
        "image": unique_name,
        "type": "image"
    }

    messages.append(message)

    print()

    print(message)

    print()

    return {

        "success": True,

        "message": message

    }


@app.post("/send-message")
async def send_message(
    sender: str = Form(...),
    receiver: str = Form(...),
    message: str = Form(...)
):
    new_message = {
        "id": str(uuid.uuid4()),
        "sender": sender,
        "receiver": receiver,
        "message": message,
        "type": "text"
    }
    messages.append(new_message)
    print("New message:")
    print(new_message)
    return {
        "success": True
    }


@app.get("/messages/{username}")
def get_messages(username: str):

    return [
        message
        for message in messages
        if (
            message["receiver"] == username
            or message["sender"] == username
        )
    ]

@app.get("/image/{filename}")
def get_image(filename: str):
    image_path = os.path.join(
        UPLOAD_FOLDER,
        filename
    )
    if os.path.exists(image_path):
        return FileResponse(
            image_path
        )
    return {
        "error": "Image not found"
    }