package network;
import models.*;
import java.io.*;
import java.net.Socket;

public class Client {
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    public interface Listener {
        void onMessage(ChatPacket packet);
    }
    public Client(
            String username,
            Listener listener
    ){
        try{
            socket =
                    new Socket(
                            "localhost",
                            5001
                    );
            in =
            new BufferedReader(
                    new InputStreamReader(
                            socket.getInputStream()
                    )
            );
            out =
            new PrintWriter(
                    socket.getOutputStream(),
                    true
            );
            // login username
            out.println(username);
            new Thread(() -> {
                try{
                    String data;
                    while(
                            (data = in.readLine())
                            != null
                    ){
                        ChatPacket packet =
                                ChatPacket.deserialize(
                                        data
                                );
                        /*
                         * When a normal message arrives,
                         * automatically confirm delivery
                         */
                        if(
                                packet.getType()
                                ==
                                MessageType.TEXT
                        ){
                            ChatPacket confirmation =
                                    new ChatPacket(
                                            packet.getReceiver(),
                                            packet.getSender(),
                                            packet.getId().toString(),
                                            MessageType.DELIVERY_UPDATE
                                    );
                            out.println(
                                    confirmation.serialize()
                            );
                        }
                        listener.onMessage(
                                packet
                        );
                    }
                }
                catch(Exception e){
                    e.printStackTrace();
                }
            }).start();
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
    public void send(
            ChatPacket packet
    ){
        out.println(
                packet.serialize()
        );
    }
}