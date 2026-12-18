import java.util.Objects;
import java.util.Scanner;

public class KiviPaberKaarid {
    public static void valik() {
        Scanner valikObj = new Scanner(System.in);
        System.out.println("Mängija 1, kivi, paber või käärid?");
        String mangija1 = valikObj.nextLine();

        for (int i = 0; i < 50; i++) {
            System.out.println(" ");
        }
        System.out.println("Mängija 2, kivi, paber või käärid?");
        String mangija2 = valikObj.nextLine();

        //  System.out.println(mängija1);
        // System.out.println(mängija2);

        if (Objects.equals(mangija1, "kivi") && Objects.equals(mangija2, "paber")) {
            System.out.println("Mängija 2 võitis");
        } else if (Objects.equals(mangija1, "kivi") && Objects.equals(mangija2, "käärid")) {
            System.out.println("Mängija 1 võitis");
        } else if (Objects.equals(mangija1, "kivi") && Objects.equals(mangija2, "kivi")) {
            System.out.println("Viik");
        } else if (Objects.equals(mangija1, "paber") && Objects.equals(mangija2, "käärid")) {
            System.out.println("Mängija 2 võitis");
        } else if (Objects.equals(mangija1, "paber") && Objects.equals(mangija2, "kivi")) {
            System.out.println("Mängija 1 võitis");
        } else if (Objects.equals(mangija1, "paber") && Objects.equals(mangija2, "paber")) {
            System.out.println("Viik");
        } else if (Objects.equals(mangija1, "käärid") && Objects.equals(mangija2, "käärid")) {
            System.out.println("Viik");
        } else if (Objects.equals(mangija1, "käärid") && Objects.equals(mangija2, "kivi")) {
            System.out.println("Mängija 2 võitis");
        } else if (Objects.equals(mangija1, "käärid") && Objects.equals(mangija2, "paber")) {
            System.out.println("Mängija 1 võitis");
        }
    }
}
