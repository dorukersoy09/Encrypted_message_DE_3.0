import requests


data = {

    "sender":"Doruk",

    "receiver":"Alice",

    "message":"Hello Alice"

}


response = requests.post(

    "http://127.0.0.1:8000/send-message",

    data=data

)


print(response.json())