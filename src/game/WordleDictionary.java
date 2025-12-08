package game;

import java.util.*;


public class WordleDictionary {
    //список для букв которые входят в слово, но не находятся на требуемых позициях
    private Set<Character> wrongPositionLetters = new HashSet<>();
    //список букв отсутствующих в слове
    private Set<Character>  incorrectLetters = new HashSet<>();
    //Мапа содержащая позиция: буква
    private Map<Integer,Character> wordlePositionMap = new LinkedHashMap<>();


    public Set<Character> getWrongPositionLetters() {
        return wrongPositionLetters;
    }

    public Set<Character> getIncorrectLetters() {
        return incorrectLetters;
    }

    public Map<Integer, Character> getWordlePositionMap() {
        return wordlePositionMap;
    }

    //метод проверки правильного слова и слова игрока;
    public String check(String actualWord, String guess) {
        if (guess.length() != 5) {
            throw new IllegalArgumentException("Guess must be exactly 5 characters long");
        }
        String info = new String();
        for (int i = 0; i < actualWord.length(); i++) {
            if (actualWord.charAt(i) == guess.charAt(i)) {
                wordlePositionMap.put(i, actualWord.charAt(i));
                info += "+";
            } else if (actualWord.contains(String.valueOf(guess.charAt(i)))) {
                wrongPositionLetters.add(guess.charAt(i));
                info += "^";
            } else {
                incorrectLetters.add(guess.charAt(i));
                info += "-";
            }
        }
        return info;
    }
}

