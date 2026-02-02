package session07;

public class Config {


    public static final int MAX_SCORE = 10;
    public static final int MIN_SCORE = 0;


    public static void main(String[] args) {


       // Config.MAX_SCORE =20;
        // báo lỗi: Cannot assign a value to final variable 'MAX_SCORE'

        System.out.println("Điểm tối đa: " + Config.MAX_SCORE);
        System.out.println("Điểm tối thiểu: " + Config.MIN_SCORE);


    }
}
