import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class App {
    public static void main(String[] args) throws Exception {
       /*
       How to play audio with java (.wav .au .aiff)

       */

       String filePath = "TIFA - NUH WANT YUH NO MORE (BUBBLE GUM RIDDIM) WASHROOM ENTERTAINMENT [NOV 2011](MP3_160K).wav ";
       File file = new File(filePath);

       try (Scanner derrick = new Scanner(System.in);
       AudioInputStream audioStream = AudioSystem.getAudioInputStream(file)) {

           Clip clip = AudioSystem.getClip(); //its a music or sound player
           clip.open(audioStream);
           //System.out.println("No problems detected!");
           
           String response = " ";
           

           while (!response.equals("Q")) {
               System.out.println(" P equals Play");
               System.out.println(" S equals Stop");
               System.out.println(" R equals Reset");
               System.out.println(" Q equals Quit");

               System.out.print("Enter your choice: ");
               response = derrick.next().toUpperCase();

               switch (response) {
                   case "P":
                   clip.start();
                       break;

                   case "S":
                   clip.stop();
                       break;

                   case "R":
                   clip.setMicrosecondPosition(0);
                       break;

                   case "Q":
                   clip.close();
                   break;
                       
               default:
                   System.out.println("invalid choice");
                   break;


               }

           }
           

       } catch(FileNotFoundException e){
           System.out.println("file not found");
        
       } catch (LineUnavailableException e) {
           System.out.println("unable to access audio resource");


       } catch (UnsupportedAudioFileException e) {
           System.out.println("Unsupported audio format");

       }
       catch (IOException e) {
           System.out.println(" Something went wrong ");

       }
       finally {
           System.out.println("bye");
       }
    }
}
