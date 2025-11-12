import java.util.*;
import java.lang.*;
import java.io.*;

public class App {
    public static void main(String[] args) {
        System.out.println("Welcome to the test");
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter a num");
        double num1 = scanner.nextDouble();
        System.out.println("enter second num");
        double num2 = scanner.nextDouble();
        System.out.println("enter an op");
        String op = scanner.next();
        double result = 0;
        switch (op) {
            case "+": 
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            default:
                System.out.println("invalid");
                break;
        }
        System.out.println("result:" + result);

    }
}
