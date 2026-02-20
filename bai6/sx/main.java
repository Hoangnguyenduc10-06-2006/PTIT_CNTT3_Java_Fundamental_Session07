package session07.bai6.sx;

public class main {
    public static void main(String[] args) {
        User u1 =new User(1,"duc1","duc123");
        User u2 =new User(2,"duc2","duc111");
        User u3 =new User(3,"duc3","duc144");

        UserManager.addUser(u1);
        UserManager.addUser(u2);
        UserManager.addUser(u3);

        // u1.id =9999; //Cannot assign a value to final variable ìd

        boolean login1 = UserManager.checkLogin("duc1","duc123");
        boolean login2 = UserManager.checkLogin("duc1sdfasd","duc123dsfasf");

        System.out.println(login1 ? "đăng nhập thành công" : "đăng nhập ko thành công");
        System.out.println(login2 ? "đăng nhập thành công" : "đăng nhập ko thành công");
    }
}
