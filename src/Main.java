import javax.sound.sampled.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;


public class Main {
    public static void main(String[] args){

        String filePath= "assets/Snake Eater.wav";
        File file = new File(filePath);
        try(Scanner scanner= new Scanner(System.in);
            AudioInputStream audioStream= AudioSystem.getAudioInputStream(file)){

            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);


            String response=" ";

            while(!response.equals("Q")){
                System.out.println("""
                        P = PLay
                        S = Stop
                        R = Reset
                        Q = Quit
                        Enter your choice:
                        """);

                response=scanner.next().toUpperCase();

                switch(response){
                    case"P"-> clip.start();
                    case"S"-> clip.stop();
                    case"R"->clip.setMicrosecondPosition(0);
                    case"Q"->clip.close();
                    default -> System.out.println("Invalid choice");
                }

            }

        }
        catch(FileNotFoundException e){
            System.out.println("Could not catch file");
        }
        catch (IOException e){
            System.out.println("Something went wrong");
        }
        catch (UnsupportedAudioFileException e){
            System.out.println("Audio file is not supported");
        } catch (LineUnavailableException e) {
            System.out.println("Unable to play audio resource");;
        }


    }
}
