package storage;


import models.Message;
import models.MessageType;
import models.MessageStatus;


import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;



public class HistoryManager {


    private static final String PATH = "history/";



    public static void save(Message msg){


        try {


            File folder = new File(PATH);


            if(!folder.exists()){
                folder.mkdirs();
            }



            String file =
                    PATH +
                    getFileName(
                            msg.getSender(),
                            msg.getReceiver()
                    );



            FileWriter writer =
                    new FileWriter(
                            file,
                            true
                    );



            writer.write(

                    msg.getId()
                    + "|"

                    + msg.getTimestamp()
                    + "|"

                    + msg.getSender()
                    + "|"

                    + msg.getReceiver()
                    + "|"

                    + safe(msg.getSenderIP())
                    + "|"

                    + safe(msg.getReceiverIP())
                    + "|"

                    + msg.getType()
                    + "|"

                    + msg.getStatus()
                    + "|"

                    + msg.getEncryptedText()

                    + "\n"

            );



            writer.close();



        } catch(Exception e){

            e.printStackTrace();

        }

    }









    public static ArrayList<Message> load(
            String user1,
            String user2
    ){


        ArrayList<Message> messages =
                new ArrayList<>();


        try {


            File file =
                    new File(
                            PATH +
                            getFileName(user1,user2)
                    );



            if(!file.exists()){

                return messages;

            }




            BufferedReader reader =
                    new BufferedReader(
                            new FileReader(file)
                    );



            String line;



            while(
                    (line = reader.readLine())
                    != null
            ){



                String[] parts =
                        line.split("\\|",9);



                if(parts.length == 9){



                    Message msg =
                            new Message(

                                    UUID.fromString(parts[0]),

                                    parts[2],

                                    parts[3],

                                    "",

                                    parts[8],

                                    MessageType.valueOf(parts[6]),

                                    LocalDateTime.parse(parts[1]),

                                    emptyToNull(parts[4]),

                                    emptyToNull(parts[5]),

                                    MessageStatus.valueOf(parts[7])

                            );



                    messages.add(msg);

                }


            }



            reader.close();



        } catch(Exception e){

            e.printStackTrace();

        }



        return messages;

    }









    public static void clearHistory(
            String user1,
            String user2
    ){


        File file =
                new File(
                        PATH +
                        getFileName(user1,user2)
                );



        if(file.exists()){

            file.delete();

        }


    }








    private static String getFileName(
            String user1,
            String user2
    ){


        if(user1.compareTo(user2)<0){

            return user1
                    +
                    "_"
                    +
                    user2
                    +
                    ".txt";

        }


        return user2
                +
                "_"
                +
                user1
                +
                ".txt";


    }








    private static String safe(String value){

        if(value == null){

            return "";

        }

        return value;

    }
    






    private static String emptyToNull(String value){

        if(value.equals("")){

            return null;

        }

        return value;

    }


}