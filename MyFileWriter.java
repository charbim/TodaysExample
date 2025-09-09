import java.io.FileWriter;
import java.io.IOException;

public class MyFileWriter {
    public static void main(String[] args) {
        aboutMe();
    }

    public static void aboutMe() {
        try (FileWriter writer = new FileWriter("cjAboutMe.txt")) { 
            writer.write("2 truths and a lie!!:\n 1. I've never chewed gum before \n 2. I can burp on command \n 3. I have a motorcycle liscense");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
