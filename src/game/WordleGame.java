package game;

import java.util.*;

public class WordleGame {
    WordleDictionaryLoader word = new WordleDictionaryLoader();

    private String answer = curentAnswer();

    private String correct = answer;

    private int steps = 6;

    private List<String> dictionary = word.loadDictionary("words_ru.txt");

    public String getAnswer(){
        return answer;
    }

    public String getCorrect() {
        return correct;
    }

    public int getSteps() {
        return steps;
    }

    public void setSteps(int steps) {
        this.steps = steps;
    }

    //Метод для выбора слова из словаря для игры.
    public String curentAnswer(){
        List<String> words = word.loadDictionary("words_ru.txt");
        Random rand = new Random();
        int index = rand.nextInt(word.loadDictionary("words_ru.txt").size());
        String result = words.get(index);
        return  result;
    }


    //Метод разбития слова на буквы для дальнешего поиска слов с их вхождением
    public List<String> help(List<String> dictionary ,
                             Set<Character> wrongPositionLetters,
                             Map<Integer,Character> wordlePositionMap,
                             Set<Character>  incorrectLetters ){

        List<String> suggestions = new ArrayList<>();

        for (String el : dictionary){
            boolean isMatch = true;
            for (Integer position : wordlePositionMap.keySet()){
                if (el.length() > position){
                    if(el.charAt(position) != wordlePositionMap.get(position)){
                        isMatch = false;
                        break;
                    }
                } else{
                    isMatch = false;
                    break;
                }
            }
            for(Character ch : wrongPositionLetters){
                if(!el.contains(ch.toString())){
                    isMatch = false;
                    break;
                }
            }
            for(Character ch : incorrectLetters){
                if(el.contains(ch.toString())){
                    isMatch = false;
                    break;
                }
            }
            if(isMatch){
                suggestions.add(el);
            }
        }
        return suggestions;
    }
}

