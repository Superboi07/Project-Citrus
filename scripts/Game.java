import java.util.Scanner;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

public class Game {
    static final String ANSI_RESET = "\u001b[0m";
    static final String ANSI_BOLD = "\u001b[1m";
    static final String ANSI_BOLD_RESET = "\u001b[22m";
    static final String ANSI_ITALICS = "\u001b[3m";
    static final String ANSI_ITALICS_RESET = "\u001b[23m";
    static final String ANSI_UNDERLINE = "\u001b[4m";
    static final String ANSI_UNDERLINE_RESET = "\u001b[24m";

    static String narraratorFont = ANSI_RESET + ANSI_BOLD;
    static String intuitionFont = ANSI_RESET + ANSI_ITALICS;
    static String playerFont = ANSI_RESET + ANSI_UNDERLINE;

    static ArrayList<Action> actions = new ArrayList<>();

    static String playerName;
    static Scanner scan = new Scanner(System.in);
    static int playerLevel = 100;
    static String gameState = "";

    public static void main(String[] args) {
        System.out.print(intuitionFont + "You feel like your name is: " + playerFont);
        playerName = scan.nextLine();
        actions.add(new Action("intuition help",
                intuitionFont + "You can always ask your " + playerFont + "intuition" + intuitionFont + " for "
                        + playerFont + "help" + intuitionFont + ".\n",
                ""));
        actions.add(new Action("use notebook", intuitionFont + "You can always " + playerFont + "use" + intuitionFont
                + " your " + playerFont + "notebook" + intuitionFont + ".\n", ""));
        actions.add(new Action("recall origin", intuitionFont + "You can typcally " + playerFont + "recall"
                + intuitionFont + " your " + playerFont + "origin" + intuitionFont + ".\n", ""));
        actions.add(new Action("inventory",
                intuitionFont + "You can typcally check your " + playerFont + "inventory" + intuitionFont + ".\n", ""));
        actions.add(new Action("exit",
                intuitionFont + "And you can always " + playerFont + "exit" + intuitionFont + " without saving.\n",
                "exit"));
        save();
        theDoor();
        help();
        while (true) {
            input();
        }
    }

    public static void input() {
        String input = scan.nextLine();
        for (Action action : actions) {
            if (input.equals(action.input)) {
                try {
                    action.output.invoke(action);
                } catch (IllegalAccessException e) {
                } catch (InvocationTargetException e) {
                }
                return;
            }
        }
    }

    public static void save() {
        // oh boy
    }

    public static void theDoor() {
        gameState = "theDoor";
        actions.add(2, new Action("interact door", intuitionFont + "You can currently " + playerFont + "interact"
                + intuitionFont + " with the " + playerFont + "door" + intuitionFont + ".\n", ""));
        System.out.println(narraratorFont + "You stand before a large door with 32 slots.");
    }

    public static void help() {
        System.out.println(intuitionFont + "You feel like your options include:");
        for (Action action : actions) {
            System.out.print(action.help);
        }
    }
}