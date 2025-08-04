package nl.huiswerk.opdrachten.Service;
import java.util.Scanner;

public class NumberChecker {

    public static String checkEvenOrOdd(int number) {
        return (number % 2 == 0) ? "Number is even" : "Number is uneven";
    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Which number would you like to check? ");
        int input = scanner.nextInt();

        String result = checkEvenOrOdd(input);
        System.out.println(result);
    }
}
