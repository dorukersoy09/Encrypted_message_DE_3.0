package storage;


import models.User;

import java.io.*;
import java.security.MessageDigest;
import java.util.ArrayList;



public class UserManager {


    private static final String FILE_PATH =
            "users/users.txt";




    private static void createFolder(){

        File folder =
                new File("users");

        if(!folder.exists())
            folder.mkdirs();

    }





    public static boolean register(
            String username,
            String password
    ){


        createFolder();



        if(userExists(username))
            return false;



        try{


            FileWriter fw =
                    new FileWriter(FILE_PATH,true);



            fw.write(
                    username+
                    ","+
                    hash(password)
                    +
                    "\n"
            );



            fw.close();


            return true;


        }catch(Exception e){

            e.printStackTrace();

        }


        return false;

    }






    public static boolean login(
            String username,
            String password
    ){


        try{


            BufferedReader br =
                    new BufferedReader(
                            new FileReader(FILE_PATH)
                    );



            String line;



            while((line=br.readLine())!=null){


                String[] parts =
                        line.split(",");



                if(parts.length==2){


                    if(parts[0].equals(username)
                            &&
                       parts[1].equals(hash(password))){

                        br.close();

                        return true;
                    }
                }
            }


            br.close();


        }catch(Exception e){}


        return false;

    }





    public static boolean userExists(
            String username
    ){


        try{


            BufferedReader br =
                    new BufferedReader(
                            new FileReader(FILE_PATH)
                    );



            String line;



            while((line=br.readLine())!=null){


                if(line.startsWith(username+",")){

                    br.close();

                    return true;
                }
            }


            br.close();



        }catch(Exception e){}



        return false;

    }







    public static ArrayList<User> getUsers(){


        ArrayList<User> users =
                new ArrayList<>();


        try{


            BufferedReader br =
                    new BufferedReader(
                            new FileReader(FILE_PATH)
                    );



            String line;



            while((line=br.readLine())!=null){


                String[] parts =
                        line.split(",");



                if(parts.length==2){


                    users.add(
                            new User(
                                    parts[0],
                                    parts[1]
                            )
                    );

                }

            }



            br.close();



        }catch(Exception e){}



        return users;

    }





    private static String hash(String text)
            throws Exception{


        MessageDigest md =
                MessageDigest.getInstance("SHA-256");


        byte[] bytes =
                md.digest(
                        text.getBytes()
                );


        StringBuilder sb =
                new StringBuilder();


        for(byte b:bytes){

            sb.append(
                    String.format("%02x",b)
            );

        }


        return sb.toString();

    }

}