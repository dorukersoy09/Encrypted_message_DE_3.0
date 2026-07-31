package ui.components;


import javafx.geometry.Insets;
import javafx.geometry.Pos;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.nio.file.Path;

import api.ApiClient;


public class ImageMessageBubble extends HBox {


    public ImageMessageBubble(
            String sender,
            Image image,
            String filename,
            String caption,
            boolean isMine
    ){


        VBox content =
                new VBox();

        
        content.setSpacing(8);

        content.setPadding(
                new Insets(10)
        );


        Label senderLabel =
                new Label(sender);


        senderLabel.setStyle(
                "-fx-text-fill:#AAAAAA;"
        );


        ImageView imageView =
                new ImageView(image);


        imageView.setFitWidth(250);

        imageView.setPreserveRatio(true);

        imageView.setOnMouseClicked(e -> {


            Stage preview =
                    new Stage();


            ImageView full =
                    new ImageView(image);


            full.setFitWidth(800);

            full.setPreserveRatio(true);


            StackPane pane =
                    new StackPane(full);


            Scene scene =
                    new Scene(
                            pane,
                            850,
                            700
                    );


            preview.setScene(scene);

            preview.setTitle(
                    "Image Preview"
            );


            preview.show();


        });

        Label captionLabel =
                new Label(caption);

    Button download =
            new Button("Download");


    download.setOnAction(e -> {


        FileChooser chooser =
                new FileChooser();


        chooser.setTitle(
                "Save Image"
        );


        chooser.setInitialFileName(
                filename
        );


        File file =
                chooser.showSaveDialog(
                        null
                );


        if(file != null){


            ApiClient api =
                    new ApiClient();


            api.downloadImageFile(
                    filename,
                    file.toPath()
            );


        }


    });

        captionLabel.setStyle(
                "-fx-text-fill:white;"
        );



        content.setStyle(
                "-fx-background-color:#313338;" +
                "-fx-background-radius:10;"
        );



        content.getChildren().addAll(
                senderLabel,
                imageView,
                captionLabel,
                download
        );



        getChildren().add(
                content
        );



        if(isMine){

            setAlignment(
                    Pos.CENTER_RIGHT
            );

        }
        else{

            setAlignment(
                    Pos.CENTER_LEFT
            );

        }


        setMaxWidth(
                Double.MAX_VALUE
        );

    }


}