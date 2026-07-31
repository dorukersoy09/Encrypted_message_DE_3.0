package ui;

import javafx.scene.image.Image;
import ui.components.ImageMessageBubble;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import crypto.CryptoUtils;
import api.ApiClient;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import com.google.gson.Gson;

import models.ApiMessage;
import models.*;
import network.Client;
import storage.HistoryManager;

import ui.components.MessageBubble;
import ui.components.UserCard;

import api.CompressorLauncher;

import java.util.HashSet;
import java.util.Set;


public class ChatWindow {


    private String selectedUser = null;


    private VBox usersPane;

    private VBox messagesBox;

    private ScrollPane messagesPane;

    private Label chatTitle;

    private ApiClient apiClient;


    private Set<String> receivedMessages =
            new HashSet<>();


    private final Gson gson =
            new Gson();



    public void show(Stage stage){


        String username =
                Session.getUsername();


        apiClient =
                new ApiClient();



        TextField search =
                new TextField();


        search.setPromptText(
                "Search users..."
        );


        search.setPrefHeight(35);



        usersPane =
                new VBox();


        usersPane.setSpacing(8);

        usersPane.setPadding(
                new Insets(10)
        );


        usersPane.setStyle(
                "-fx-background-color:#202225;"
        );



        ScrollPane usersScroll =
                new ScrollPane(
                        usersPane
                );


        usersScroll.setFitToWidth(true);


        usersScroll.setPrefWidth(260);


        usersScroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );


        usersScroll.setStyle(
                "-fx-background:#202225;" +
                "-fx-background-color:#202225;"
        );



        VBox leftSide =
                new VBox(
                        search,
                        usersScroll
                );


        VBox.setVgrow(
                usersScroll,
                Priority.ALWAYS
        );



        chatTitle =
                new Label(
                        "Select a user"
                );


        chatTitle.setStyle(
                "-fx-font-size:20;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:white;"
        );



        Label online =
                new Label(
                        "Online"
                );


        online.setStyle(
                "-fx-text-fill:#43B581;"
        );



        VBox header =
                new VBox(
                        chatTitle,
                        online
                );


        header.setSpacing(5);


        header.setPadding(
                new Insets(15)
        );


        header.setStyle(
                "-fx-background-color:#2B2D31;"
        );



        messagesBox =
                new VBox();

        messagesBox.setFillWidth(true);
        messagesBox.setSpacing(10);


        messagesBox.setPadding(
                new Insets(15)
        );


        messagesPane =
                new ScrollPane(
                        messagesBox
                );


        messagesPane.setFitToWidth(true);


        messagesPane.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );


        messagesPane.setStyle(
                "-fx-background:#202225;"
        );


        messagesBox.setStyle(
                "-fx-background-color:#202225;"
        );
                TextField input =
                new TextField();


        input.setStyle(
                "-fx-background-color:#313338;" +
                "-fx-text-fill:white;" +
                "-fx-prompt-text-fill:#AAAAAA;"
        );


        input.setPromptText(
                "Type a message..."
        );


        HBox.setHgrow(
                input,
                Priority.ALWAYS
        );



        Button send =
                new Button("Send");


        Button imageButton =
                new Button("📷");



        Button clearHistory =
                new Button(
                        "Clear History"
                );



        send.setStyle(
                "-fx-background-color:#5865F2;" +
                "-fx-text-fill:white;"
        );



        clearHistory.setStyle(
                "-fx-background-color:#313338;" +
                "-fx-text-fill:white;"
        );



        HBox bottom =
                new HBox(
                        10,
                        input,
                        imageButton,
                        send,
                        clearHistory
                );


        bottom.setPadding(
                new Insets(10)
        );



        BorderPane center =
                new BorderPane();



        center.setTop(
                header
        );


        center.setCenter(
                messagesPane
        );


        center.setBottom(
                bottom
        );



        BorderPane root =
                new BorderPane();



        root.setLeft(
                leftSide
        );


        root.setCenter(
                center
        );



        root.setStyle(
                "-fx-background-color:#202225;"
        );




        search.textProperty()
        .addListener(
                (obs,oldValue,newValue)->{


                    for(javafx.scene.Node node :
                            usersPane.getChildren()){


                        if(node instanceof UserCard card){


                            boolean visible =
                                    card.getUsername()
                                    .toLowerCase()
                                    .contains(
                                            newValue.toLowerCase()
                                    );


                            card.setVisible(
                                    visible
                            );


                            card.setManaged(
                                    visible
                            );

                        }

                    }

                }
        );



        /*
         ==========================
              MESSAGE REFRESH
         ==========================
        */


        Timeline messageChecker =
                new Timeline(

                        new KeyFrame(
                                Duration.seconds(1),

                                e -> {


                                    String response =
                                            apiClient.getMessages(
                                                    username
                                            );



                                    if(response.equals("[]"))
                                        return;



                                    ApiMessage[] incoming =
                                            gson.fromJson(
                                                    response,
                                                    ApiMessage[].class
                                            );



                                    for(ApiMessage msg : incoming){



                                        if(
                                                receivedMessages.contains(
                                                        msg.getId()
                                                )
                                        )
                                            continue;



                                        receivedMessages.add(
                                                msg.getId()
                                        );



                                        if(
                                                msg.getType()
                                                .equals("text")
                                        ){



                                            Platform.runLater(() -> {


                                                boolean isMine =
                                                        msg.getSender()
                                                        .equals(username);



                                                MessageBubble bubble =
                                                        new MessageBubble(
                                                                msg.getSender(),
                                                                msg.getMessage(),
                                                                "Now",
                                                                isMine
                                                        );



                                                messagesBox
                                                        .getChildren()
                                                        .add(
                                                                bubble
                                                        );



                                                messagesPane
                                                        .setVvalue(1.0);



                                            });



                                        }



                                        else if(
                                                msg.getType()
                                                .equals("image")
                                        ){



                                            new Thread(() -> {


                                                Image image =
                                                        apiClient.downloadImage(
                                                                msg.getImage()
                                                        );



                                                if(image != null){



                                                    Platform.runLater(() -> {



                                                        boolean isMine =
                                                                msg.getSender()
                                                                .equals(username);



                                                        ImageMessageBubble bubble =
                                                                new ImageMessageBubble(
                                                                        msg.getSender(),
                                                                        image,
                                                                        msg.getImage(),
                                                                        msg.getCaption(),
                                                                        isMine
                                                                );



                                                        messagesBox
                                                                .getChildren()
                                                                .add(
                                                                        bubble
                                                                );



                                                        messagesPane
                                                                .setVvalue(1.0);



                                                    });


                                                }


                                            }).start();



                                        }



                                    }



                                }

                        )

                );



        messageChecker.setCycleCount(
                Timeline.INDEFINITE
        );


        messageChecker.play();
                /*
         ==========================
              CLIENT CONNECTION
         ==========================
        */


        Client client =
                new Client(

                        username,


                        packet -> {



                            String id =
                                    packet.getSender()
                                    +
                                    packet.getMessage();



                            if(
                                    receivedMessages.contains(id)
                            )
                                return;



                            receivedMessages.add(id);



                            Platform.runLater(() -> {



                                /*
                                 =====================
                                      USER LIST
                                 =====================
                                */


                                if(
                                    packet.getType()
                                    ==
                                    MessageType.USER_LIST
                                ){



                                    usersPane
                                            .getChildren()
                                            .clear();



                                    String[] users =
                                            packet.getMessage()
                                            .split(",");



                                    for(String user : users){



                                        if(
                                                user.equals(username)
                                        )
                                            continue;



                                        UserCard card =
                                                new UserCard(
                                                        user,
                                                        true
                                                );



                                        card.setOnMouseClicked(e -> {



                                            selectedUser =
                                                    user;



                                            chatTitle
                                                    .setText(
                                                            user
                                                    );



                                            messagesBox
                                                    .getChildren()
                                                    .clear();



                                            /*
                                             Future:
                                             Load selected conversation
                                            */



                                        });



                                        usersPane
                                                .getChildren()
                                                .add(
                                                        card
                                                );



                                    }



                                    return;

                                }






                                /*
                                 =====================
                                      TEXT MESSAGE
                                 =====================
                                */


                                if(
                                    packet.getType()
                                    ==
                                    MessageType.TEXT
                                ){



                                    String decrypted =
                                            CryptoUtils.decrypt(
                                                    packet.getMessage()
                                            );



                                    boolean isMine =
                                            packet.getSender()
                                            .equals(username);



                                    MessageBubble bubble =
                                            new MessageBubble(
                                                    packet.getSender(),
                                                    decrypted,
                                                    "Now",
                                                    isMine
                                            );



                                    messagesBox
                                            .getChildren()
                                            .add(
                                                    bubble
                                            );



                                    messagesPane
                                            .setVvalue(1.0);



                                    return;

                                }



                            });



                        }

                );
                        /*
         ==========================
              SEND MESSAGE
         ==========================
        */


        send.setOnAction(e -> {


            if(selectedUser == null)
                return;



            String text =
                    input.getText();



            if(text.isBlank())
                return;



            apiClient.sendMessage(
                    username,
                    selectedUser,
                    text
            );



            /*
             Do not add bubble here.
             Timeline/WebSocket will add it.
             This prevents duplicates.
            */



            input.clear();



        });




        /*
         ==========================
              SEND IMAGE
         ==========================
        */


        imageButton.setOnAction(e -> {


            if(selectedUser == null)
                return;



            CompressorLauncher.open(
                    username,
                    selectedUser
            );


        });





        /*
         ==========================
              CLEAR HISTORY
         ==========================
        */


        clearHistory.setOnAction(e -> {


            if(selectedUser == null)
                return;



            HistoryManager.clearHistory(
                    username,
                    selectedUser
            );



            messagesBox
                    .getChildren()
                    .clear();



        });






        /*
         ==========================
              SHOW WINDOW
         ==========================
        */


        Scene scene =
                new Scene(
                        root,
                        1100,
                        700
                );



        var css =
                getClass()
                .getResource(
                        "dark.css"
                );



        if(css != null){


            scene.getStylesheets()
                    .add(
                            css.toExternalForm()
                    );


        }




        stage.setScene(
                scene
        );



        stage.setTitle(
                "JavaFXEncryptor 3.0 - "
                +
                username
        );



        stage.show();



    }


}