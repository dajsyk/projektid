import java.util.Scanner;

public class MarioKart {
    public static void showCharacters () {
        System.out.println("Tere tulemast Mario Karti!");
        System.out.println("Vali oma karakter");

        System.out.println( "\n == Mario Kart == " );
        System.out.println( "1) Mario" );
        System.out.println( "2) Shrek" );
        System.out.println( "3) Sid" );
        System.out.println( "4) Elsa" );
        System.out.println( "5) Anna" );
        System.out.println( ">" );
    }
    public static void choosingCharacter () {
        Scanner guessObj = new Scanner(System.in);
        int character = guessObj.nextInt();

        switch (character) {
            case 1:
                System.out.println ("Sa valisid Mario");
                break;

            case 2:
                System.out.println ("Sa valisid Shreki");
                break;

            case 3:
                System.out.println ("Sa valisid Sidi");
                break;

            case 4:
                System.out.println ("Sa valisid Elsa");
                break;
            case 5:
                System.out.println ("Sa valisid Anna");
                break;


        }

    }

}
