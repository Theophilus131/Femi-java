package files.readers;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class CustomDataReader {

    public static void main(String[] args) {

        try {
            String filePath = "C:\\Users\\Administrator\\Account.java";

            Path path = Path.of(filePath);

            List<String> data = Files.readAllLines(path);

            System.out.println(data);

        } catch (IOException e) {
            e.printStackTrace();
        }



    }
}
