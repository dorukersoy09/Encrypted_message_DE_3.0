package ui;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class CompressorView {

    public static VBox create(
            Runnable backAction
    ){

        VBox root = new VBox(20);

        root.setPadding(
                new Insets(20)
        );

        root.setStyle(
                "-fx-background-color:#202225;"
        );


        Label title =
                new Label(
                        "Image Compressor"
                );

        title.setStyle(
                "-fx-font-size:24;" +
                "-fx-text-fill:white;" +
                "-fx-font-weight:bold;"
        );


        Label drop =
                new Label(
                        "Drag image here"
                );

        drop.setStyle(
                "-fx-background-color:#313338;" +
                "-fx-text-fill:white;" +
                "-fx-padding:80;" +
                "-fx-font-size:18;"
        );


        Button back =
                new Button(
                        "← Back to Chat"
                );


        back.setOnAction(e ->
                backAction.run()
        );


        root.getChildren().addAll(
                title,
                drop,
                back
        );


        return root;

    }

}