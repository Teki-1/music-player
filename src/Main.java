import javax.sound.sampled.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;


public class Main {
    public static void main(String[] args){

        String filePath= "assets/Snake Eater.wav";
        File file = new File(filePath);
        try(AudioInputStream audioStream= AudioSystem.getAudioInputStream(file)){
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();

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
