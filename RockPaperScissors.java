import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("          CASTLE OF DRACULA");
        System.out.println("==========================================");

        System.out.print("\nWhat is your name, traveller? ");
        String name = scanner.next();

        System.out.println("\nAh... " + name + ". A brave one. Let us see how brave.\n");

        System.out.println("It is a cold and stormy night.");
        System.out.println("You see a big dark castle far away.");
        System.out.println("The heavy doors shut behind you. BANG.\n");

        System.out.println("Two red eyes open in the dark...\n");

        System.out.println(">> I am Count Dracula.");
        System.out.println(">> Beat me and the doors will open.");
        System.out.println(">> Lose and you stay here... forever. As one of us.\n");

        System.out.println("He smiles. His sharp teeth shine in the dark.\n");

        System.out.print("How many rounds? (3 or 5): ");
        int rounds = scanner.nextInt();

        Game game = new Game(name, rounds);
        game.start();
    }
}

abstract class Player
{
    private String name;
    private int score;

    public Player(String name)
    {
        this.name = name;
        this.score = 0;
    }

    public abstract String makeMove();

    public void incrementScore()
    {
        score++;
    }

    public String getName()
    {
        return name;
    }

    public int getScore()
    {
        return score;
    }
}

class HumanPlayer extends Player
{
 Scanner scanner = new Scanner(System.in);

    public HumanPlayer(String name)
    {
        super(name);
    }

    public String makeMove()
    {
        System.out.println("\nChoose your move:");
        System.out.println("1. Rock");
        System.out.println("2. Paper");
        System.out.println("3. Scissors");
     
      int choice;

do {
    System.out.print("Enter (1/2/3): ");
    choice = scanner.nextInt();

    if (choice < 1 || choice > 3) {
        System.out.println("Invalid! Enter 1, 2 or 3.");
    }
} while (choice < 1 || choice > 3);

        if (choice == 1)
        {
            return "Rock";
        }
        else if (choice == 2)
        {
            return "Paper";
        }
        else
        {
            return "Scissors";
        }
    }
}

class DraculaPlayer extends Player
{
    Random random = new Random();
    String[] moves = {"Rock", "Paper", "Scissors"};

    public DraculaPlayer()
    {
        super("Count Dracula");
    }

    public String makeMove()
    {
        int index = random.nextInt(moves.length);
        return moves[index];
    }
}

class Stats
{
   ArrayList<String> history = new ArrayList<>();

    public void addResult(String result)
    {
        history.add(result);
    }

    public void printHistory()
    {
        System.out.println("\n--- Match History ---");

        for (int i = 0; i < history.size(); i++)
        {
            System.out.println("Round " + (i + 1) + " : " + history.get(i));
        }
    }
}

class Game
{
    private Player human;
    private Player dracula;
    private Stats stats;
    private int totalRounds;

    public Game(String playerName, int totalRounds)
    {
        this.human = new HumanPlayer(playerName);
        this.dracula = new DraculaPlayer();
        this.stats = new Stats();
        this.totalRounds = totalRounds;
    }

    public void start()
    {
        for (int round = 1; round <= totalRounds; round++)
        {
            System.out.println("\n========== ROUND " + round + " / " + totalRounds + " ==========");

            String humanMove = human.makeMove();
            String draculaMove = dracula.makeMove();

            System.out.println("\nYou     : " + humanMove);
            System.out.println("Dracula : " + draculaMove);

            String result = getResult(humanMove, draculaMove);
            System.out.println(result);

            stats.addResult(humanMove + " vs " + draculaMove + " -> " + result);
        }

        showFinalResult();
    }

    private String getResult(String humanMove, String draculaMove)
    {
        if (humanMove.equals(draculaMove))
        {
            return "DRAW!";
        }

        boolean humanWins =
                (humanMove.equals("Rock") && draculaMove.equals("Scissors")) ||
                (humanMove.equals("Paper") && draculaMove.equals("Rock")) ||
                (humanMove.equals("Scissors") && draculaMove.equals("Paper"));

        if (humanWins)
        {
            human.incrementScore();
            return human.getName() + " wins this round!";
        }
        else
        {
            dracula.incrementScore();
            return "Dracula wins this round!";
        }
    }

    private void showFinalResult()
    {
        stats.printHistory();

        System.out.println("\n========== FINAL RESULT ==========");
        System.out.println(human.getName() + " : " + human.getScore());
        System.out.println("Dracula : " + dracula.getScore());

        if (human.getScore() > dracula.getScore())
        {
            System.out.println("\nCount Dracula shouts -- Impossible! No one beats me!");
            System.out.println("The castle starts to shake. The doors fly open.");
            System.out.println("You escaped the Castle of Dracula!");
            System.out.println("You are a true vampire hunter.");
        }
        else if (dracula.getScore() > human.getScore())
        {
            System.out.println("\nHe whispers -- A deal is a deal.");
            System.out.println("You feel two sharp points on your neck.");
            System.out.println("You will never see the sun again.");
            System.out.println("You are now part of his castle. Forever.");
        }
        else
        {
            System.out.println("\nHe says -- You are... different. Not in 500 years.");
            System.out.println("A small side door opens.");
            System.out.println("You did not win. But you are still alive.");
            System.out.println("And that is enough for tonight.");
        }
    }
}