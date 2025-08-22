import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);

        CEPConsultation consultTheCep = new CEPConsultation();

        System.out.println("Provide a CEP number: ");
        var CEP = read.nextLine();

        try {
            Address newAddress = consultTheCep.searchAddress(CEP);
            System.out.println(newAddress);
            FileCreator generator = new FileCreator();
            generator.saveJson(newAddress);
        } catch (RuntimeException | IOException e) {
            System.out.println(e.getMessage());
            System.out.println("Finish the aplication.");
        }
    }
}

