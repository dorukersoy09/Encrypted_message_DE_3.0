package network;

import models.*;
import storage.HistoryManager;

import java.io.*;
import java.net.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;


public class Server {

    private static final Map<String, ClientHandler> clients =
            new ConcurrentHashMap<>();


    public static void main(String[] args) throws Exception {

        ServerSocket serverSocket =
                new ServerSocket(5001);

        System.out.println("Server running on port 5001...");


        while(true){

            Socket socket =
                    serverSocket.accept();

            new ClientHandler(socket).start();

        }
    }



    static class ClientHandler extends Thread {

        private Socket socket;

        private BufferedReader in;

        private PrintWriter out;

        private String username;

        private String ip;



        public ClientHandler(Socket socket){

            this.socket = socket;

            this.ip =
                    socket
                    .getInetAddress()
                    .getHostAddress();

        }



        public void run(){

            try{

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



                // Receive username
                username = in.readLine();



                System.out.println(
                        "USER CONNECTED: " + username
                );



                clients.put(
                        username,
                        this
                );



                broadcastUsers();



                String data;


                while(
                        (data = in.readLine()) != null
                ){

                    ChatPacket packet =
                            ChatPacket.deserialize(
                                    data
                            );



                    if(
                            packet.getType()
                            ==
                            MessageType.DELIVERY_UPDATE
                    ){

                        handleDeliveryUpdate(packet);

                        continue;

                    }



                    ClientHandler receiver =
                            clients.get(
                                    packet.getReceiver()
                            );



                    if(receiver != null){


                        Message message =
                                new Message(
                                        packet.getSender(),
                                        packet.getReceiver(),
                                        "",
                                        packet.getMessage(),
                                        packet.getType()
                                );


                        message.setSenderIP(
                                ip
                        );


                        message.setReceiverIP(
                                receiver.ip
                        );


                        message.setStatus(
                                MessageStatus.SENT
                        );



                        HistoryManager.save(
                                message
                        );



                        receiver.out.println(
                                packet.serialize()
                        );

                    }

                }


            }
            catch(Exception e){

                e.printStackTrace();

            }
            finally{

                disconnect();

            }

        }



        private void handleDeliveryUpdate(
                ChatPacket packet
        ){

            ClientHandler sender =
                    clients.get(
                            packet.getReceiver()
                    );


            if(sender != null){

                sender.out.println(
                        packet.serialize()
                );

            }

        }




        private void broadcastUsers(){

            String users =
                    String.join(
                            ",",
                            clients.keySet()
                    );


            System.out.println(
                    "Broadcasting users: "
                    + users
            );



            ChatPacket packet =
                    new ChatPacket(
                            "SERVER",
                            "ALL",
                            users,
                            MessageType.USER_LIST
                    );



            for(ClientHandler client :
                    clients.values()){


                client.out.println(
                        packet.serialize()
                );

            }

        }




        private void disconnect(){

            if(username != null){

                clients.remove(username);


                System.out.println(
                        "USER DISCONNECTED: "
                        + username
                );


                broadcastUsers();

            }

        }

    }

}