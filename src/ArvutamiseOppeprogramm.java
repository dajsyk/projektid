import java.util.Scanner;

public class ArvutamiseOppeprogramm {
    public static void peastArvutamine() {

        Scanner numberObj = new Scanner(System.in);
        System.out.println(" Mis numbriga (1-9) tahad harjutada?");
        int num = numberObj.nextInt();

        for (int i = 1; i <= 9; i++) {
            System.out.println(num + "*" + i + " =");
            int vastus = numberObj.nextInt();

            if (vastus == num * i) {
                System.out.println("Õige vastus");
            } else {
                System.out.println("Vale vastus");
            }

        }
    }
}

