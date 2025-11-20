import java.util.*;

class InvalidPlayerCountException extends Exception {
    public InvalidPlayerCountException(String m) { super(m); }
}

class InvalidNameException extends Exception {
    public InvalidNameException(String m) { super(m); }
}

class Player {
    private String name;
    private int position;

    public Player(String name) throws InvalidNameException {
        if (name.trim().isEmpty()) throw new InvalidNameException("Name cannot be empty.");
        this.name = name;
        this.position = 0;
    }

    public String getName() { return name; }
    public int getPosition() { return position; }
    public void move(int d) { position += d; }
    public void reset() { position = 0; }
}

abstract class Dice {
    public abstract int roll();
}

class NormalDice extends Dice {
    private Random r = new Random();
    public int roll() { return r.nextInt(6) + 1; }
}

class Game {
    protected int goal = 30;
}

class LudoGame extends Game {
    private Player[] players;
    private Dice dice;

    public LudoGame(Player[] players, Dice dice) {
        this.players = players;
        this.dice = dice;
    }

    private void checkKill(Player current) {
        for (Player p : players) {
            if (p != current && p.getPosition() == current.getPosition()) {
                p.reset();
                System.out.println(p.getName() + " was killed and sent back to start.");
            }
        }
    }

    public void start() {
        Scanner sc = new Scanner(System.in);
        boolean end = false;

        while (!end) {
            for (Player p : players) {
                System.out.println(p.getName() + "'s turn");
                sc.nextLine();

                int d = dice.roll();
                System.out.println("Rolled: " + d);

                int newPos = p.getPosition() + d;

                if (newPos > goal) {
                    System.out.println("Cannot move past " + goal);
                } 
                else {
                    p.move(d);
                    checkKill(p);
                }

                System.out.println("Position: " + p.getPosition());
                System.out.println();

                if (p.getPosition() == goal) {
                    System.out.println(p.getName() + " won the game.");
                    end = true;
                    break;
                }
            }
        }
    }
}

public class Ludo3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Number of players (2–4): ");
            int n = sc.nextInt();
            sc.nextLine();

            if (n < 2 || n > 4) throw new InvalidPlayerCountException("Players must be 2 to 4.");

            Player[] p = new Player[n];

            for (int i = 0; i < n; i++) {
                System.out.print("Player " + (i + 1) + " name: ");
                p[i] = new Player(sc.nextLine());
            }

            Dice dice = new NormalDice();
            LudoGame game = new LudoGame(p, dice);
            game.start();
        }

        catch (InputMismatchException e) {
            System.out.println("Invalid input type.");
        }

        catch (InvalidPlayerCountException e) {
            System.out.println(e.getMessage());
        }

        catch (InvalidNameException e) {
            System.out.println(e.getMessage());
        }

        catch (Exception e) {
            System.out.println("Unexpected error occurred.");
        }
    }
}
