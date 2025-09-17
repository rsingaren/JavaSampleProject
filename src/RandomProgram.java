import java.util.Random;

public class RandomProgram {
    public static void main(String[] args) {
        int number1, number2;
        double number3;
        boolean isHeads;
        Random random = new Random();
        number1 = random.nextInt();
        //rolling a dice..
        number2 = random.nextInt(1,7);
        // generates a random decimal number between 0.0(inclusive) and 1.0(exclusive).
        number3 = random.nextDouble();
        // coin flip outcomes
        isHeads = random.nextBoolean();
        System.out.println(number1);
        System.out.println(number2);
        System.out.println(number3);
        if(isHeads){
            System.out.println("HEADS!");
        }
        else{
            System.out.println("TAILS!");
        }
    }
}
