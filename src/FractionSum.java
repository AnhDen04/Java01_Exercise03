import java.util.Scanner;

public class FractionSum {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //Tử số phân số 1 (a)
        System.out.print("Enter numerator 1: ");
        int numerator1 = scanner.nextInt();
        //Mẫu số phân số 1 (b)
        System.out.print("Enter denominator 1: ");
        int denominator1 = scanner.nextInt();
        //Tử số phân số 2 (c)
        System.out.print("Enter numerator 2: ");
        int numerator2 = scanner.nextInt();
        //Mẫu số phân số 2 (d)
        System.out.print("Enter denominator 2: ");
        int denominator2 = scanner.nextInt();

        //Tính tổng hai phân số
        int resultNumerator = (numerator1 * denominator2) + (denominator1 * numerator2);
        int resultDenominator = denominator1 * denominator2;
        System.out.println("Result: " + resultNumerator + "/" + resultDenominator);

        scanner.close();
    }
}
