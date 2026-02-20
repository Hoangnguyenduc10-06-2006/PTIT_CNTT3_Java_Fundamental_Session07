package session07.bai6.sx;

import java.util.ArrayList;
import java.util.List;

public class UserManager {
    private static List<User> users = new ArrayList<>();

    public static void addUser(User newuser){
        users.add(newuser) ;
    }
    public  static  boolean checkLogin(String username, String password){

//        for (int i =0;i<users.size();i++){
//            User u = users.get(i);
//            if( u.getUsername().equals(username) && u.getPassword().equals(password)){
//                return true ;
//            }
//        }
//        return false ;

        for (User u : users){
            if (u.getUsername().equals(username) && u.getPassword().equals(password)){
                return true ;
            }
        }
        return false ;
    }
}
