import java.util.Scanner;

public class SwitchIllustration {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a weekday: ");
        String day = input.nextLine();
        //Java 14 enhanced switch feature.
        switch(day) {
            case "Monday", "Thursday" -> System.out.println("Push day!");
            case "Tuesday", "Friday" -> System.out.println("Pull day!");
            case "Wednesday" -> System.out.println("Leg day!");
            case "Sunday" -> System.out.println("Rest day!");
            default -> System.out.println("Invalid day!");
        }
        input.close();
    }
}
