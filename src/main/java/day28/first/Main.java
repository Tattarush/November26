package day28.first;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Path path = Path.of("Modern_notes.txt");

        String content = "Новая строка для записи";

        try{
            Files.writeString(path, content, StandardOpenOption.CREATE, StandardOpenOption.APPEND);


            List<String> stringList = Files.readAllLines(path);
            for (String str : stringList) {
                System.out.println(str);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
