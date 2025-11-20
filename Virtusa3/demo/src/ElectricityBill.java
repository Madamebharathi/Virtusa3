import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter num of units");
        int units=sc.nextInt();
        double bill=sc.nextDouble();
        if (units==90){
            bill=units*1;
        }
        else if (units<=150){
            bill=(90 * 1)+(units-90)*1.5;
        }
        else if (units<=200) {
            bill = (90 * 1) + (60 * 1.5) + (units - 200) * 1.5;
        }
        else {
            bill = (90 * 1) + (60 * 1.5) + (50 * 2) + (40 * 2.5) + (units - 240) * 3;
        }
    }
}
