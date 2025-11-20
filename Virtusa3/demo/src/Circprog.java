import java.util.*;
public class Circprog {
    public void calc(double radius){
        double area,circ;
        area=3.14*radius*radius;
        circ=2*3.14*radius;
        System.out.println("Area is "+area);
        System.out.println("Circ is "+circ);
    }
    public static void main(String[] args) {
        double radius;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter radius");
        radius=sc.nextDouble();
        Circprog c=new Circprog();
        c.calc(radius);
    }
}
