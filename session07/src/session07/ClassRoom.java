package session07;

public class ClassRoom {
    private static int classFund =0 ;
    private String nameStudent ;

    public ClassRoom(String nameStudent) {
        this.nameStudent = nameStudent;
    }

    public int Fund(int money){
        return classFund +=money;
    }
    public static  void totalFund(){
        System.out.print("tổng quỹ: " +classFund);
    }

    public static void main(String[] args) {
        ClassRoom student =new ClassRoom("duc");
        student.Fund(60000);
        ClassRoom student2 =new ClassRoom("duc2");
        student2.Fund(10000);
        ClassRoom student3 =new ClassRoom("duc3");
        student3.Fund(90000);
        ClassRoom student4 =new ClassRoom("duc4");

        ClassRoom.totalFund();
    }

}
