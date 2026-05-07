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

    public void exit() {
        System.exit(0);
    }
}
