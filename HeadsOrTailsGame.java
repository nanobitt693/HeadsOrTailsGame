import java.util.Random;
import java.util.Scanner;
public class HeadsOrTailsGame {
    public static void main(String[] args) {
        Random random = new Random();
        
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
            System.out.println("You won!");
        } else {
            System.out.println("You lost!");
        }

    }
}