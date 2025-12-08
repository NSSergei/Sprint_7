package game;

import java.io.FileWriter;
import java.io.IOException;

public class Logger  {
    public static  void logToFile(String massage){
        try (FileWriter writer = new FileWriter("log.txt", true)){
            writer.write(massage);
            writer.write("\n");
        } catch (IOException e){
            System.out.println("Ошибка при записи в файл: " + e.getMessage());
        }
    }
}
