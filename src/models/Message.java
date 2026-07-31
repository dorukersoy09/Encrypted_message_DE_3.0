package models;


import java.time.LocalDateTime;
import java.util.UUID;



public class Message {


    private UUID id;


    private String sender;

    private String receiver;


    private String plainText;

    private String encryptedText;


    private MessageType type;


    private LocalDateTime timestamp;


    private String senderIP;

    private String receiverIP;


    private MessageStatus status;



    public Message(
            String sender,
            String receiver,
            String plainText,
            String encryptedText,
            MessageType type
    ){

        this.id = UUID.randomUUID();

        this.sender=sender;

        this.receiver=receiver;

        this.plainText=plainText;

        this.encryptedText=encryptedText;

        this.type=type;

        this.timestamp=LocalDateTime.now();

        this.status=MessageStatus.SENT;
    }
    public Message(
            UUID id,
            String sender,
            String receiver,
            String plainText,
            String encryptedText,
            MessageType type,
            LocalDateTime timestamp,
            String senderIP,
            String receiverIP,
            MessageStatus status
    ){

        this.id = id;

        this.sender = sender;

        this.receiver = receiver;

        this.plainText = plainText;

        this.encryptedText = encryptedText;

        this.type = type;

        this.timestamp = timestamp;

        this.senderIP = senderIP;

        this.receiverIP = receiverIP;

        this.status = status;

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



    public String getPlainText(){
        return plainText;
    }



    public String getEncryptedText(){
        return encryptedText;
    }



    public MessageType getType(){
        return type;
    }



    public LocalDateTime getTimestamp(){
        return timestamp;
    }



    public String getSenderIP(){
        return senderIP;
    }



    public void setSenderIP(String ip){
        senderIP=ip;
    }



    public String getReceiverIP(){
        return receiverIP;
    }



    public void setReceiverIP(String ip){
        receiverIP=ip;
    }



    public MessageStatus getStatus(){
        return status;
    }



    public void setStatus(MessageStatus status){
        this.status=status;
    }


    public void setTimestamp(LocalDateTime timestamp){
        this.timestamp = timestamp;
    }


    public void setId(UUID id){
        this.id = id;
    }


    public void setPlainText(String plainText){
        this.plainText = plainText;
    }


    public void setEncryptedText(String encryptedText){
        this.encryptedText = encryptedText;
    }


    public void setType(MessageType type){
        this.type = type;
    }


    public void setSender(String sender){
        this.sender = sender;
    }


    public void setReceiver(String receiver){
        this.receiver = receiver;
    }


    @Override
    public String toString(){

        return "Message{" +
                "id=" + id +
                ", sender='" + sender + '\'' +
                ", receiver='" + receiver + '\'' +
                ", type=" + type +
                ", timestamp=" + timestamp +
                ", senderIP='" + senderIP + '\'' +
                ", receiverIP='" + receiverIP + '\'' +
                ", status=" + status +
                '}';

    }
    
}