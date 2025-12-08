package game;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class WordleDictionaryLoader {

    public List<String> loadDictionary(String fileName) {
        List<String> newList = new ArrayList<>();
        try (BufferedReader dictionary = new BufferedReader(new FileReader(fileName))) {
            while (dictionary.ready()) {
                String line = dictionary.readLine();
                if (line.length() == 5) {
                    //String line_2 = line.toLowerCase().replace(); если понадобится изменения ё на е и нижний регистр
                    newList.add(line);
                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return newList;
    }
}

