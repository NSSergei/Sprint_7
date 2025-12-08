package game;

import java.io.IOException;
import java.util.Scanner;


public class Wordle {

    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);

        WordleDictionaryLoader wordleDictionaryLoader = new WordleDictionaryLoader();
        WordleGame wordleGame = new WordleGame();
        WordleDictionary wordleDictionary = new WordleDictionary();

        System.out.println(""" 
                Давай сыграем в Wordle.
                Тебе нужно будет угодать слово из 5 букв,
                и у тебя будет 6 попыток для этого.
                Если будет сложно ты всегда можешь воспользоваться функцией подсказка
                Но знай если ты воспользуешься подсказкой сразу не угадав хотя-бы одну бувы, она
                покажет тебе любое слово из словаря
                """
        );

        System.out.println();
        System.out.println("Сейчас будет загадано слово");


        //String correct = test_2.getAnswer();
        System.out.println(wordleGame.getCorrect());

        Logger.logToFile("Начата игра Wordle.");
        while (wordleGame.getSteps() > 0) {
            System.out.println("Введите слово ");
            String answer = scanner.nextLine().toLowerCase();
            Logger.logToFile("Пользователь ввёл слово: " + answer);

            if (answer.equals("help")) {
                if (wordleGame.getSteps() == 6) {
                    System.out.println("Вы запросили подсказку раньше попытки, " +
                            "вам будет показано произвольное слово " +
                            "из словаря длиной 5 букв");
                    System.out.println(wordleGame.curentAnswer());
                    continue;
                } else {
                    System.out.println(wordleGame.help(wordleDictionaryLoader.loadDictionary("words_ru.txt"),
                            wordleDictionary.getWrongPositionLetters(), wordleDictionary.getWordlePositionMap(),
                            wordleDictionary.getIncorrectLetters()));
                    continue;
                }
            }
            System.out.println("позиции букв относительно вашего ответа : \n" +
                    wordleDictionary.check(wordleGame.getCorrect(), answer));
            //полностью корректно
            System.out.println("Правильные буквы в правильных позициях : \n" +
                    wordleDictionary.getWordlePositionMap());//только буква
            System.out.println("Правильные буквы в неправильной позиции : \n" +
                    wordleDictionary.getWrongPositionLetters());
            //некоректные буквы
            System.out.println("Буквы не входящие в слово : \n" +
                    wordleDictionary.getIncorrectLetters());
            wordleGame.setSteps(wordleGame.getSteps() - 1);
            System.out.println("Кол-во попыток составляет : " + wordleGame.getSteps());


            try {
                if (answer.length() != 5) {
                    throw new WrongWordLengthException("Длина слова должна быть ровно 5 символов");
                }

                if (!wordleDictionaryLoader.loadDictionary("words_ru.txt").contains(answer)) {
                    throw new WordNotFoundException("Слово '" + answer + "' отсутствует в словаре");
                }

                if (wordleDictionary.check(wordleGame.getCorrect(), answer).equals("+++++")) {
                    System.out.println("Вы угадали слово");
                    Logger.logToFile("Игрок угадал слово: " + answer);
                    break;
                }
            } catch (WrongWordLengthException e) {
                System.out.println("Ошибка: " + e.getMessage());
                Logger.logToFile("Ошибка: " + e.getMessage());

            } catch (WordNotFoundException e) {
                System.out.println("Ошибка: " + e.getMessage());
                ;
                Logger.logToFile("Ошибка: " + e.getMessage());
            }
        }
        if (wordleGame.getSteps() == 0) {
            System.out.println("Вы проиграли");
        }
        Logger.logToFile("Игра завершена.");

    }
}