package session07.bai6.sx;

public class User {
    public final int id ;
    private String username ;
    private String password;

    public User(int id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }

    @Override

    /*
    * - toString là phương thức có sẵn của java
    * - biến obj thành chuỗi
    * */
    public String toString(){
        return "mã sinh viên:" + id +
                "\n họ tên: " + username +
                "\n mật khẩu: " + password;
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
