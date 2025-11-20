import java.util.*;

public class Ludo1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        System.out.print("Number of players (2–4): ");
        int n = sc.nextInt();
        sc.nextLine();

        if (n < 2 || n > 4) {
            System.out.println("Invalid number of players.");
            return;
        }

        String[] names = new String[n];
        int[] pos = new int[n];
        int goal = 30;

        for (int i = 0; i < n; i++) {
            System.out.print("Player " + (i + 1) + " name: ");
            names[i] = sc.nextLine();
            pos[i] = 0;
        }

        System.out.println("Game started. Press ENTER to roll.");

        boolean end = false;

        while (!end) {
            for (int i = 0; i < n; i++) {

                System.out.println(names[i] + "'s turn");
                sc.nextLine();

                int dice = r.nextInt(6) + 1;
                System.out.println("Rolled: " + dice);

                pos[i] += dice;

                if (pos[i] > goal) {
                    pos[i] -= dice;
                    System.out.println("Cannot move past " + goal);
                }

                System.out.println("Position: " + pos[i]);
                System.out.println();

                if (pos[i] == goal) {
                    System.out.println(names[i] + " won the game.");
                    end = true;
                    break;
                }
            }
        }
    }
}
