import java.util.Scanner;

public class MultiplyLargeNumbers {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        String num1 = sc.nextLine();

        System.out.print("Enter second number: ");
        String num2 = sc.nextLine();

        // If either number is zero, the product is zero
        if (num1.equals("0") || num2.equals("0")) {
            System.out.println("Product: 0");
            return;
        }

        int n1 = num1.length();
        int n2 = num2.length();
        int[] result = new int[n1 + n2];  // to store the multiplication result

        // Multiply each digit from the end of both strings
        for (int i = n1 - 1; i >= 0; i--) {
            for (int j = n2 - 1; j >= 0; j--) {
                int d1 = num1.charAt(i) - '0';  // convert char to int
                int d2 = num2.charAt(j) - '0';
                int mul = d1 * d2;               // multiply two digits

                int posLow = i + j + 1;          // where to put the last digit
                int posHigh = i + j;             // where the carry goes

                int sum = mul + result[posLow];  // add any previous value
                result[posLow] = sum % 10;       // keep last digit
                result[posHigh] += sum / 10;     // carry to the next position
            }
        }

        // Build the result string (skip leading zeros)
        StringBuilder sb = new StringBuilder();
        for (int num : result) {
            if (!(sb.length() == 0 && num == 0)) {
                sb.append(num);
            }
        }

        System.out.println("Product: " + sb.toString());
        sc.close();
    }
}

