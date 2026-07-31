package models;

public class Session {

    private static User currentUser;

    public static void setUser(User user) {
        currentUser = user;
    }


    public static User getUser() {
        return currentUser;
    }


    public static String getUsername() {

        if(currentUser == null)
            return null;

        return currentUser.getUsername();
    }


    public static void logout(){

        currentUser = null;
    }
}