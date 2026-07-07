import java.awt.*;
import java.util.Random;

public class Try {

    public static final int x_second =45000;

    public static final int x = 500;

    public static final int y = 500;

    public static void main(String[] args) throws AWTException {

        Robot robot = new Robot();

        Random random = new Random();

        while(true) {

            robot.mouseMove(random.nextInt(x),random.nextInt(y));

            try {

                Thread.sleep(x_second);

            }

            catch(InterruptedException e) {

                e.printStackTrace();

            }

        }




    }
}
