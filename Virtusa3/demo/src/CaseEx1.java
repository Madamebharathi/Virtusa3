import java.util.Scanner;

public class CaseEx1 {
    public void show(int ch) {
        switch (ch) {
            case 1:
                System.out.println("I am bharathi...");
                break;
            case 2:
                System.out.println("I am tina..");
                break;
        }
    }
    public static void main(String[] args) {
        int ch;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter choice");
        ch=sc.nextInt();
        CaseEx1 c1=new CaseEx1();
        c1.show(ch);
    }
}
