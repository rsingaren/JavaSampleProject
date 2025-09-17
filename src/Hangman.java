import java.io.*;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Hangman {
    public static void main(String[] args) {
        String filePath = "src/words.txt";
        ArrayList<String> words = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                words.add(line.trim());
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        } catch (IOException e) {
            System.out.println("Something went wrong");
        }
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int index = random.nextInt(words.size());
        String word = words.get(index);
        ArrayList<Character> wordList = new ArrayList<>();
        int wrongGuesses = 0;
        for (int i = 0; i < word.length(); i++){
            wordList.add('_');
        }
        while (wrongGuesses < 6) {
            System.out.println(getHangmanArt(wrongGuesses));
            System.out.print("Word: ");
            for (char c : wordList) {
                System.out.print(c + " ");
            }
            System.out.println();
            System.out.print("Guess a letter: ");
            char guess = scanner.next().toLowerCase().charAt(0);
            if(word.indexOf(guess) >= 0) {
                System.out.println("CORRECT GUESS");
                for(int i = 0; i < word.length(); i++){
                    if (word.charAt(i) == guess){
                        wordList.set(i, guess);
                    }
                }
                if (!wordList.contains('_')){
                    System.out.println(getHangmanArt(wrongGuesses));
                    System.out.println("YOU WIN!!");
                    System.out.println("The word was: " + word);
                    break;
                }
            }
            else {
                wrongGuesses++;
                System.out.println("WRONG GUESS");
            }
        }
        if (wrongGuesses >= 6) {
            System.out.print(getHangmanArt(wrongGuesses));
            System.out.println("GAME OVER!!");
            System.out.println("The word was: " + word);
        }

        scanner.close();

    }
    static String getHangmanArt(int wrongGuesses){
        return switch(wrongGuesses) {
            case 0 -> """
                    
                    
                    
                      """;
            case 1 -> """
                       o
                    
                    
                      """;
            case 2 -> """
                       o
                       |
                    
                      """;
            case 3 -> """
                       o
                      /|
                      
                      """;
            case 4 -> """
                       o
                      /|\\
                      
                      """;
            case 5 -> """
                       o
                      /|\\
                      /
                      """;
            case 6 -> """
                       o
                      /|\\
                      / \\
                      """;
            default -> "";
        };
    }
}
