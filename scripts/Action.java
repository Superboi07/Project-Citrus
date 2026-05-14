import java.lang.reflect.Method;

public class Action {
    public String input;
    public String help;
    public Method output;

    public Action(String in, String halp, String out) {
        input = in;
        help = halp;
        try {
            output = this.getClass().getDeclaredMethod(out);
        } catch (NoSuchMethodException e) {
        }
    }

    public static void exit() {
        System.exit(0);
    }

    public static void help() {
        Game.help();
    }
    
    public static void notebook() {
        Game.notebook();
    }

    public static void inventory() {
        Game.inventory();
    }

    public static void status() {
        Game.status();
    }

    public static void origin() {
        Game.recall("origin");
    }
}
