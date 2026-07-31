package models;

public class ApiMessage {

    private String sender;
    private String receiver;
    private String caption;
    private String image;
    private String message;
    private String type;
    private String id;

    public String getId(){
        return id;
    }
    public String getSender() {
        return sender;
    }

    public String getReceiver() {
        return receiver;
    }

    public String getCaption() {
        return caption;
    }

    public String getImage() {
        return image;
    }

    public String getMessage() {
        return message;
    }

    public String getType() {
        return type;
    }

}