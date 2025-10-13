package files.writers;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class CustomDataWriter {
    /*
    IOException
    FileNotFoundException
    securityException

     */

    public static void main(String[] args) {

        try {
            String data = "writing to file ";

            String directoryPath = "C:\\Users\\Administrator\\";
            String fileName = "data.txt";
            Path path = Paths.get(directoryPath);

            if(!Files.exists(path)){
                createFile(directoryPath, fileName);
            }

            System.out.println(path);
            Files.writeString(path, data);

        }catch (IOException e){
            e.printStackTrace();
        }

    }

    private static void createFile(String directoryPath, String fileNAme) {

        try {
            Path path = Paths.get(directoryPath, fileNAme);
            Files.createFile(path);

        }catch (IOException e){
            e.printStackTrace();
        }

    }
}
