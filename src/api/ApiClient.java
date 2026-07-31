package api;

import java.net.URI;
import java.net.URLEncoder;
import java.net.URL;
import java.io.InputStream;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import javafx.scene.image.Image;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;


public class ApiClient {
    private static final String SERVER = "http://192.168.84.171:8000";
    private final HttpClient client;

    public ApiClient(){
        client = HttpClient.newHttpClient();
    }

    public String getMessages(String username) {
        try {
            HttpRequest request =
                    HttpRequest.newBuilder()
                    .uri(
                        URI.create(
                            SERVER + "/messages/" + username
                        )
                    )
                    .GET()
                    .build();
            HttpResponse<String> response =
                    client.send(
                        request,
                        HttpResponse.BodyHandlers.ofString()
                    );
            return response.body();
        } catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }

    public String sendMessage(
                String sender,
                String receiver,
                String message
        ) {
            try {
                String formData =
                        "sender=" + URLEncoder.encode(sender, "UTF-8")
                        + "&receiver=" + URLEncoder.encode(receiver, "UTF-8")
                        + "&message=" + URLEncoder.encode(message, "UTF-8");
                HttpRequest request =
                        HttpRequest.newBuilder()
                        .uri(
                            URI.create(
                                SERVER + "/send-message"
                            )
                        )
                        .header(
                            "Content-Type",
                            "application/x-www-form-urlencoded"
                        )
                        .POST(
                            HttpRequest.BodyPublishers.ofString(formData)
                        )
                        .build();
                HttpResponse<String> response =
                        client.send(
                            request,
                            HttpResponse.BodyHandlers.ofString()
                        );
                return response.body();
            } catch(Exception e){
                e.printStackTrace();
                return null;
            }
        }
        public String getImageUrl(String filename){
            return SERVER + "/image/" + filename;
        }
       public Image downloadImage(String filename){

    try{

        URL url =
                new URL(
                    SERVER + "/image/" + filename
                );


        InputStream stream =
                url.openStream();


        return new Image(stream);


    }
    catch(Exception e){

        e.printStackTrace();

        return null;

    }

} // <-- downloadImage ends here



public void downloadImageFile(
        String filename,
        Path destination
){

    try{


        URL url =
                new URL(
                    SERVER + "/image/" + filename
                );


        try(
            InputStream input =
                    url.openStream();

            FileOutputStream output =
                    new FileOutputStream(
                            destination.toFile()
                    )
        ){


            byte[] buffer =
                    new byte[4096];


            int bytes;


            while(
                    (bytes = input.read(buffer))
                    != -1
            ){

                output.write(
                        buffer,
                        0,
                        bytes
                );

            }

        }


    }
    catch(Exception e){

        e.printStackTrace();

    }

}

} // <-- ApiClient class ends here