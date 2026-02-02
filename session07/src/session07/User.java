

package session07;

public class User  {
    public final int id ;
    public  String username  ;
    public  String password  ;

    public User(int id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }

    public void print(){
        System.out.println("mã sinh vieen "+ id);
        System.out.println("tên sinh vieen "+ username);
        System.out.println("maatjk khảu sinh vieen "+ password);
    }
}
