import java.util.Random;
import java.util.Scanner;
public class HeadsOrTailsGame {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Who are you?");
        System.out.println(">");

        String name = scanner.nextLine();

        System.out.println("Hello, " + name + "!");

        int headsCount = 0;
        int tailsCount = 0;

        System.out.println("Tossing a coin...");

        for(int i = 1; i < 4; i++) {
            if(random.nextInt()%2 == 0) {
                headsCount++;
                System.out.println("Round" + i + ": Heads");
            } else {
                tailsCount++;
                System.out.println("Round" + i + ": Tails");
            }
        }
        System.out.println("Heads:" + headsCount + ", Tails:" + tailsCount);

        if (headsCount > tailsCount) {
            System.out.println(name + " won!");
        } else {
            System.out.println(name + "lost!");
        }

    }
}