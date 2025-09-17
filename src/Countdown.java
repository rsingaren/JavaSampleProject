import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

public class Countdown {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter # of seconds to countdown from: ");
            int seconds = sc.nextInt();
            Timer timer = new Timer();
            TimerTask task = new TimerTask() {
                int count = seconds;
                @Override
                public void run() {
                    System.out.println(count);
                    count--;
                    if (count < 0) {
                        System.out.println("HAPPY NEW YEAR!");
                        timer.cancel();
                    }
                }
            };
            timer.scheduleAtFixedRate(task, 0, 1000);
        }
    }
