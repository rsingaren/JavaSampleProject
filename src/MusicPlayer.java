import javax.sound.sampled.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class MusicPlayer {
    public static void main(String[] args) {
        //audio files supported with java (.wav, .au, .aiff).
        String filePath = "src/01 - P.T. Adamczyk - The Voice In My Head.wav";
        File audioFile = new File(filePath);
        try(AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(audioFile)){
            Scanner scanner = new Scanner(System.in);
            //music player which allows to load an audio file and can play, stop, reset and quit.
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            String response = "";
            while(!response.equals("Q")){
                System.out.println("P = Play");
                System.out.println("S = Stop");
                System.out.println("R = Reset");
                System.out.println("Q = Quit");
                System.out.println("Enter your choice: ");
                response = scanner.next().toUpperCase();
                switch(response){
                    case "P" -> clip.start();
                    case "S" -> clip.stop();
                    case "R" -> clip.setMicrosecondPosition(0);
                    case "Q" -> clip.close();
                    default -> System.out.println("Wrong choice");
                }
            }
        }
        catch (FileNotFoundException e) {
            System.out.println("Could not locate file");
        } catch (UnsupportedAudioFileException e) {
            // if we use .mp3 file.
            System.out.println("Audio file is not supported");
        } catch (LineUnavailableException e) {
            //If other resource is playing this audio file or is unplayable for some reason.
            System.out.println("Unable to access the audio resource");
        } catch (IOException e) {
            System.out.println("Something went wrong");
        } finally {
            System.out.println("BYE!");
        }
    }
}
