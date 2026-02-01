package csc2290program1;
//Brandon Engel, 2/14/22, brandonengel1006@gmail.com, 2290, Program 1, and FSC Honor Code.
//this receives my scanner and random

import com.sun.jdi.connect.IllegalConnectorArgumentsException;
import java.lang.reflect.InvocationTargetException;
import java.util.Scanner;
import java.util.Random;

public class CSC2290Program1 {

    public static void showMainMenu() {
        // prints out the main menu 
        System.out.print("-----------------------------------------------------\n"
                + " |       Are You Smarter Than a Third Grader       | \n"
                + " |-------------------------------------------------| \n"
                + " |  1. Math Practice                               | \n"
                + " |  2. Race to the Finish (Addition)               | \n"
                + " |  3. Race to the Finish (Subtraction)            | \n"
                + " |  4. Race to the Finish (Multiplication)         | \n"
                + " |  5. Race to the Finish (Division)               | \n"
                + " |  6. Guess the Number                            | \n"
                + " |  7. Exit                                        | \n"
                + " --------------------------------------------------- \n"
                + " Enter your choice: ");
    }

    public static void showMathPracticeMenu() {
        // prints out the math practice questions
        System.out.print("-----------------------------------------------------\n"
                + " |       Let's Practice Some Math Questions        | \n"
                + " |-------------------------------------------------| \n"
                + " |  1. Addition                                    | \n"
                + " |  2. Subtraction                                 | \n"
                + " |  3. Multiplication                              | \n"
                + " |  4. Division                                    | \n"
                + " |  5. Return to Main Menu                         | \n"
                + " --------------------------------------------------- \n"
                + " Enter your choice: ");
    }

    public static int readAndVerifyChoice(Scanner in, int numChoices) {
        while (true) {
            String input = in.nextLine();
            if (input.length() == 1) {
                int num = Integer.parseInt(input);
                if (num < 6) {
                    break;
                } else if (num > 5) {
                    System.out.println("Invalid choice. Please try again.");
                }
                return numChoices;
            }
        }
        // if the number is only 1 digit, it's now returning 
        // an integer after receiving a string
        
    public static boolean containsOnlyDigits(String input) {
        int n = input.length();
        for (int i = 1; i < n; i++) {
            if (input.charAt(i) != input.charAt(0)) {
                return false;
            }
        }
        return true;
    }

    public static int readAndVerifyInt(Scanner in, int num1, int num2, String op) {
        while (true) {
            String input = in.nextLine();

        }
    }

    public static void mathPractice(Scanner in, Random rng) {
        while (true) { // addition
            if (inputs.equals("1")) {
                System.out.println("Here are five Addition questions to practice:");

                int sum;
                sum = 0;
                for (int i = 0; i < 5; i++) {
                    int num1 = rng.nextInt(1, 12);
                    int num2 = rng.nextInt(1, 12);
                    int input = Integer.parseInt(input);
                    int sum1 = num1 + num2;

                    inputs = input.nextLine();
                    System.out.println(num1 + "+" + num2 + "=");
                    System.out.println(input + " " + sum1 + "" + (input == sum));
                    if (input == sum1) {
                        System.out.println("Correct");
                        xcorrect++;
                    } else {
                        System.out.println("Incorrect. The correct answer is: ");
                        System.out.println(num1 + "+" + num2 + "=" + sum1);
                    }
                    if (i == 5) {
                        System.out.printf("You got %d out of 5 correct.\n\n");
                        System.out.println("You can now practice some more or return to the Main Menu.");
                        mathPractice(in, rng);
                    }
                }   // whenever the user picks 1, it will be addition
                    // which says what answers you got right or wrong.
                    // when you get the answer wrong, it'll show you the right answer
            }
            while (true) { // Subtraction
                if (inputs.equals("2")) {
                    System.out.println("Here are five Subtraction questions to practice:");

                    int sum;
                    sum = 0;
                    for (int i = 0; i < 5; i++) {
                        int num1 = rng.nextInt(1, 12);
                        int num2 = rng.nextInt(1, 12);
                        int input = Integer.parseInt(input);
                        int sum1 = num1 + num2;

                        inputs = input.nextLine();
                        System.out.println(num1 + "-" + num2 + "=");
                        System.out.println(input + " " + sum1 + " " + (input == sum));
                        if (input == sum1) {
                            System.out.println("Correct");
                            xcorrect++;
                        } else {
                            System.out.println("Incorrect. The correct answer is: ");
                            System.out.println(num1 + "-" + num2 + "=" + sum1);
                        }
                        if (i == 5) {
                            System.out.printf("You got %d out of 5 correct.\n\n");
                            System.out.println("You can now practice some more or return to the Main Menu.");
                            mathPractice(in, rng);
                        }
                    }
                    // whenever the user picks two, it will be subtraction
                    // which says what answers you got right or wrong.
                    // when you get the answer wrong, it'll show you the right answer
                }
                while (true) { // multiplicatiom
                    if (inputs.equals("3")) {
                        System.out.println("Here are five Multiplication questions to practice:");

                        int sum;
                        sum = 0;
                        for (int i = 0; i < 5; i++) {
                            int num1 = rng.nextInt(1, 12);
                            int num2 = rng.nextInt(1, 12);
                            int input = Integer.parseInt(input);
                            int sum1 = num1 + num2;

                            inputs = input.nextLine();
                            System.out.println(num1 + "x" + num2 + "=");
                            System.out.println(input + " " + sum1 + "" + (input == sum));
                            if (input == sum1) {
                                System.out.println("Correct");
                                xcorrect++;
                            } else {
                                System.out.println("Incorrect. The correct answer is: ");
                                System.out.println(num1 + "x" + num2 + "=" + sum1);
                            }
                            if (i == 5) {
                                System.out.printf("You got %d out of 5 correct.\n\n");
                                System.out.println("You can now practice some more or return to the Main Menu.");
                                mathPractice(in, rng);
                            }
                        }// whenever the user picks three, it will be multiplication
                        // which says what answers you got right or wrong.
                        // when you get the answer wrong, it'll show you the right answer
                    }
                    while (true) { // division
                        if (inputs.equals("4")) {
                            System.out.println("Here are five division questions to practice:");

                            int sum;
                            sum = 0;
                            for (int i = 0; i < 5; i++) {
                                int num1 = rng.nextInt(1, 12);
                                int num2 = rng.nextInt(1, 12);
                                int input = Integer.parseInt(input);
                                int sum1 = num1 + num2;

                                inputs = input.nextLine();
                                System.out.println(num1 + "/" + num2 + "=");
                                System.out.println(input + " " + sum1 + "" + (input == sum));
                                if (input == sum1) {
                                    System.out.println("Correct");
                                    xcorrect++;
                                } else {
                                    System.out.println("Incorrect. The correct answer is: ");
                                    System.out.println(num1 + "/" + num2 + "=" + sum1);
                                }
                                if (i == 5) {
                                    System.out.printf("You got %d out of 5 correct.\n\n");
                                    System.out.println("You can now practice some more or return to the Main Menu.");
                                    mathPractice(in, rng);
                                }
                            }// whenever the user picks four, it will be division
                            // which says what answers you got right or wrong.
                            // when you get the answer wrong, it'll show you the right answer
                        }
                    }
                }

    

    public static void displayRaceToTheFinishMenu(String op) {
        System.out.println("-----------------------------------------------------\n"
                + " |                Race to the Finish               | \n"
                + " |-------------------------------------------------| \n"
                + " |  You have 10 seconds to answer as many          | \n"
                + " |  addition questions as possible.                | \n"
                + " |  Both the Questions and the Timer will start    | \n"
                + " |  once you type anything and click \"Enter\".      | \n"
                + " --------------------------------------------------- ");
    }

    public static int raceToTheFinish(Scanner in, Random rng, String op) {

    }

    public static void displayGuessMenu() {
        System.out.println("-----------------------------------------------------\n"
                + " |       How Quickly Can You Guess My Number       | \n"
                + " |-------------------------------------------------| \n"
                + " |  Let's play the childhood number guessing game! | \n"
                + " |  I'll choose a number between 1 and 100. Your   | \n"
                + " |  job is to guess my number as quickly as you    | \n"
                + " |  can. Can you beat the best previous time?      | \n"
                + " |                                                 | \n"
                + " |    --- Timer starts once you hit \"Enter\" ---    | \n"
                + " --------------------------------------------------- \n"
                + "\n"
                + " Enter your guess (between 1 and 100): ");
    }

    public static float numberGuessingGame(Scanner in, Random rng) {
        //timer
        long start = System.currentTimeMillis();
        long end = System.currentTimeMillis();
        long total = end - start / 1000;
        long sec = total % 60;
        // there are 60 seconds for the timer
        
        long best = 0;
        long x = sec;
        sec = best;
        best = x;
        int num = rng.nextInt(1,100);
        
        while (true){
            System.out.print( "Enter your guess (between 1 and 100): ");
            String ch = in.nextLine();
            readAndVerifyGuess(in, ch);
            
            if (ch.equals(num))
                System.out.println("You have guessed the correct number!");
                System.out.printf("Total time take: %d seconds", sec);
                break;
        }
            else if (Integer.parseInt(ch) < num){
                System.out.println("Your guess is too low.");
        }
            else if (Integer.parseInt(ch) > num){
                System.out.println("Your guess is too high.");
        }
    }
        if (best < sec){
            System.out.println("This was your first time playing. As such, your time of %d seconds is the \n" +
"current best time!");
}
        else{
            System.out.println("You just beat your previous best time of 32.5 seconds!\n" +
"The new best time is now %d seconds.");
}
    public static int readAndVerifyGuess(Scanner in) {

    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random rng = new Random(777);

        while (true) {
            showMainMenu();

            // scan users choice 
            int num = in.nextInt();

            // perform appropriate action based on user's choice
            if (num == 1) {
                System.out.println("print 1");
            } else if (num == 2) {
                System.out.println("print 2");
            } else if (num == 3) {
                System.out.println("print 3");
            } else if (num == 4) {
                System.out.println("print 5");
            } else if (num == 5) {
                System.out.println("print 5");
            } else if (num == 6) {
                System.out.println("print 6");
            } else if (num == 7) {
                break;
            }

        }

    }
}
