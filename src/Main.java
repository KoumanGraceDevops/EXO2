import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random random = new Random();

        int secretNumber = random.nextInt(100) + 1;
        int attempts = 0;
        int maxAttempts = 10;

        System.out.println("Jeu de devinette");
        System.out.println("Trouve le nombre entre 1 et 100");

        while (attempts < maxAttempts) {

            System.out.print("Tentative " + (attempts + 1) + " : ");
            int userGuess = input.nextInt();
            attempts++;

            if (userGuess < secretNumber) {
                System.out.println("Nombre trop petit");
            }
            else if (userGuess > secretNumber) {
                System.out.println("Nombre trop grand");
            }
            else {
                System.out.println("Gagné en " + attempts + " tentatives");
                input.close();
                return;
            }
        }

        System.out.println("Perdu. Le nombre était : " + secretNumber);
        input.close();
    }
}
