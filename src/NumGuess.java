import java.util.Scanner;

public class NumGuess {
    public static void numberGuesser (){

    int num = (int) (Math.random() * 10) + 1;

    //Initialize a Scanner class for user input

    Scanner guessObj = new Scanner(System.in);

    System.out.println("Guess a number between 1 and 10:");

    int numGuess = guessObj.nextInt();

    while(num != numGuess) {
        System.out.println("Wrong answer");
        if (num > numGuess) {
            System.out.println("You guessed too low");
            System.out.println("Guess a number between 1 and 10:");
            Scanner guessObj2 = new Scanner(System.in);
            numGuess = guessObj2.nextInt();
        } else {
            System.out.println("You guessed too high");
            System.out.println("Guess a number between 1 and 10:");
            Scanner guessObj2 = new Scanner(System.in);
            numGuess = guessObj2.nextInt();
        }
    }

    System.out.println("You got it!!");
}

}
