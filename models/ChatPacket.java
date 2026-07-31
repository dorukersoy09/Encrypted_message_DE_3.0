package models;


import java.time.LocalDateTime;
import java.util.UUID;



public class ChatPacket {


    private UUID id;

    private String sender;

    private String receiver;

    private String message;

    private MessageType type;

    private MessageStatus status;

    private LocalDateTime timestamp;




    public ChatPacket(
            String sender,
            String receiver,
            String message,
            MessageType type
    ){

        this.id = UUID.randomUUID();

        this.sender = sender;

        this.receiver = receiver;

        this.message = message;

        this.type = type;

        this.status = MessageStatus.SENT;

        this.timestamp = LocalDateTime.now();

    }






    public ChatPacket(
            UUID id,
            String sender,
            String receiver,
            String message,
            MessageType type,
            MessageStatus status,
            LocalDateTime timestamp
    ){

        this.id = id;

        this.sender = sender;

        this.receiver = receiver;

        this.message = message;

        this.type = type;

        this.status = status;

        this.timestamp = timestamp;

    }







    public UUID getId(){
        return id;
    }


    public String getSender(){
        return sender;
    }


    public String getReceiver(){
        return receiver;
    }


    public String getMessage(){
        return message;
    }


    public MessageType getType(){
        return type;
    }


    public MessageStatus getStatus(){
        return status;
    }


    public LocalDateTime getTimestamp(){
        return timestamp;
    }







    public String serialize(){


        return id
                + "|"
                + sender
                + "|"
                + receiver
                + "|"
                + type
                + "|"
                + status
                + "|"
                + timestamp
                + "|"
                + message;


    }







    public static ChatPacket deserialize(String data){



        String[] parts =
                data.split("\\|",7);



        return new ChatPacket(

                UUID.fromString(parts[0]),

                parts[1],

                parts[2],

                parts[6],

                MessageType.valueOf(parts[3]),

                MessageStatus.valueOf(parts[4]),

                LocalDateTime.parse(parts[5])

        );


    }


}