package javaAsignment;
import java.util.Scanner;
public class NumberAnalyzer {
    /**
     * Starts the Number Analyzer application.
     * Displays the menu and handles the user's choices
     * until the user selects the exit option.
     * test
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {

            System.out.println("\nNumber Analyzer Menu");
            System.out.println("=========================");
            System.out.println("1 - Print Numbers 10 to 1");
            System.out.println("2 - Print Even/Odd Report");
            System.out.println("3 - Check Number Type");
            System.out.println("4 - Calculate Sum Between Two Numbers");
            System.out.println("5 - Exit");
            System.out.println("=========================");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    printNumbersDescending();
                    break;

                case 2:
                    printEvenOrOdd();
                    break;

                case 3:
                    System.out.print("Enter a number: ");
                    int number = scanner.nextInt();

                    System.out.println(checkNumberType(number));
                    break;

                case 4:
                    System.out.print("Enter first number: ");
                    int number1 = scanner.nextInt();

                    System.out.print("Enter second number: ");
                    int number2 = scanner.nextInt();

                    System.out.println("Sum = " + calculateSum(number1, number2));
                    break;

                case 5:
                    System.out.println("Thank you for using Number Analyzer.");
                    break;

                default:
                    System.out.println("Invalid Choice");

            }

        } while (choice != 5);

    }
    public static void printNumbersDescending(){
        for(int number = 10; number >= 1; number--){
            System.out.println(number);
        }
    }
    public static void printEvenOrOdd(){
        for(int number = 1; number <= 10; number++){
            if(number %2 == 0){
                System.out.println(number+"=>Even");
            }else{
                System.out.println(number+"->Odd");
            }
        }
    }
    /**
     * Determines whether the given number is positive,
     * negative, or zero.
     *
     * @param number the integer that needs to be checked
     * @return the type of the number as a String
     */
    public static String checkNumberType(int number) {

        if (number > 0) {
            return "Positive";
        } else if (number < 0) {
            return "Negative";
        } else {
            return "Zero";
        }

    }
    /**
     * Adds two integer values together.
     * @param number1 the first integer value
     * @return the result of adding the two numbers
     */
    public static int calculateSum(int number1, int number2) {
        int sum = number1 + number2;
        return sum;
    }
}