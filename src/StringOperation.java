import java.util.Scanner;
public class StringOperation {
    public static void main(String[] args) {
        String name = "Ramireddy Singareddy";
        String instructor = "   Bro Code   ";
        String email;
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your email: ");
        email = input.nextLine();
        int length = name.length();
        char letter = name.charAt(0);
        int firstOccurence = name.indexOf(" ");
        int lastOccurence = name.lastIndexOf("e");
        String upperCase = name.toUpperCase();
        String lowerCase = name.toLowerCase();
        String trimmed = instructor.trim(); //removes leading and trailing white spaces.
        String replaced = name.replace('e', 's');
        boolean empty = name.isEmpty();
        boolean stringContainsChar = name.contains(" ");
        boolean stringsEqual = upperCase.equals(lowerCase);
        boolean stringsIgnoreCaseEqual =  upperCase.equalsIgnoreCase(lowerCase);
        String username = email.substring(0, email.indexOf("@"));
        String domainName = email.substring(email.indexOf('@')+1);
        System.out.println(length);
        System.out.println(letter);
        System.out.println(firstOccurence);
        System.out.println(lastOccurence);
        System.out.println(upperCase);
        System.out.println(lowerCase);
        System.out.println(trimmed);
        System.out.println(replaced);
        System.out.println(empty);
        System.out.println(stringContainsChar);
        System.out.println(stringsEqual);
        System.out.println(stringsIgnoreCaseEqual);
        System.out.println(username);
        System.out.println(domainName);
        //Ternary operator : variable = (condition) ? ifTrue : ifFalse;

    }
}
