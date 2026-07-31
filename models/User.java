package models;

import java.util.UUID;

public class User {


    private UUID id;

    private String username;

    private String password;

    private String profilePicture;



    public User(String username,String password){

        this.id = UUID.randomUUID();

        this.username=username;

        this.password=password;

        this.profilePicture="";
    }



    public UUID getId(){
        return id;
    }


    public String getUsername(){
        return username;
    }


    public String getPassword(){
        return password;
    }


    public String getProfilePicture(){
        return profilePicture;
    }


    public void setProfilePicture(String picture){

        this.profilePicture=picture;
    }


    @Override
    public String toString(){

        return username;
    }
}