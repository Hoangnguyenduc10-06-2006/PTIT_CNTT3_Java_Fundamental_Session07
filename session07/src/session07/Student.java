package session07;

public class Student {
    private String idStudent;
    private String nameStudnet;

    static int totalStudent = 0;

    public void getInfo() {
        System.out.println("mã sinh viên: "+idStudent);
        System.out.println("Tên sinh viên: "+nameStudnet);
    }



    public static int getTOTALSTUDENT() {
        return totalStudent;
    }

    public Student(String idStudent, String nameStudnet) {
        this.idStudent = idStudent;
        this.nameStudnet = nameStudnet;
        totalStudent++;
    }

    public static void main(String[] args) {
        Student student1 = new Student("sv01","hoàng nguyên đức");
        student1.getInfo();
        System.out.println("tổng số sinh viên: "+Student.getTOTALSTUDENT());
    }
}
