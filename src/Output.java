import java.util.Scanner;
public class Output {
    public static void  main(String[] args) {
        String name = "Ramireddy";
        int gta = 6;
        double pi = 3.14159;
        char gender = 'M';
        boolean isAdmin = true;
        System.out.println(name + " " + gta + " " + pi + " " + gender + " " + isAdmin);
        // Area of a rectangle.
        double width = 0;
        double height = 0;
        double area = 0;
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the width: ");
        width = input.nextDouble();
        System.out.print("Enter the height: ");
        height = input.nextDouble();
        area =  width * height;
        System.out.println("The area is: " + area);
        input.close();


    }
}
