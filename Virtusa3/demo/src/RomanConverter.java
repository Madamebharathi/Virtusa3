//import java.util.Scanner;
//
//public class RomanConverter {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.print("Enter a number: ");
//        int num = input.nextInt();
//        if (num <1 || num > 9999) {
//            System.out.println("Please enter a number between 1 and 9999");
//        }
//        else {
//            System.out.println(num + " = " + toRoman(num));
//        }
//        //for (int num = 1; num <= 9999; num++)
//        input.close();
//    }
//
//    public static String toRoman(int num) {
//        int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
//        String[] symbols = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
//
////        StringBuilder roman = new StringBuilder();
//        String result = "";
//
//        for (int i = 0; i < values.length; i++) {
//            while (num >= values[i]) {
//                num -= values[i];
//                result += symbols[i];
//                //roman.append(symbols[i]);
//            }
//        }
//        return result;
//    }
//}
//
import java.util.Scanner;

public class RomanConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number (1 to 9999): ");
        int num = sc.nextInt();

        if (num < 1 || num > 9999) {
            System.out.println("Please enter a number between 1 and 9999.");
        } else {
            System.out.println("Roman numeral: " + toRoman(num));
        }

        sc.close();
    }

    public static String toRoman(int num) {
        int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] symbols = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

        String roman = ""; // Start with an empty string

        for (int i = 0; i < values.length; i++) {
            while (num >= values[i]) {
                num -= values[i];
                roman += symbols[i]; // Concatenate using +=
            }
        }
        return roman;
    }
}
