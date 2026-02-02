package session07;

public class session07_2 {


    public static void main(String[] args) {

        int a = 10;
        int b = a;
//        b=20;
        System.out.println("a = " + a);
        System.out.println("b = " + b);



        student7_2 s1 = new student7_2();
        s1.name = "An";


        student7_2 s2 = s1;


//        s2.name = "Bình";


        System.out.println("s1.name = " + s1.name);
        System.out.println("s2.name = " + s2.name);
    }
    /**
     * nguyên thủy: khi gắn gán b= a thì giá trị của a sẽ dc sao chép và gán cho b nên khi thay đổi b thì ko thay đổi a
     * obj: khi gán s1 =s2 thif sẽ cùng trot đến 1 obg nên khi thay đổi nó sẽ thay đổi cả hai
     * */
}
