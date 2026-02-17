//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Ball ball = new Ball();

        Spiller spiller1 = new Spiller(ball, true);
        Spiller spiller2 = new Spiller(ball, false);

        spiller1.start();
        spiller2.start();
    }
}
