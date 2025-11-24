import TrieStructure.Trie;
import Utils.Strings;
import java.util.Scanner;
import Utils.Validator;

public class Menu {
    Scanner scanner = new Scanner(System.in);
    Trie trie = new Trie();

    public void start(){
        while (true) {
            printMenu();
            System.out.print("Choose the option (0-6): ");
            int choice;
            try {
                choice = Validator.validateMenuChoice(scanner.nextLine());
            } catch (Exception e){
                System.out.println("Error: " + e.getMessage());
                continue;
            }
            switch (choice) {
                case 1 -> insertWord();
                case 2 -> containWord();
                case 3 -> checkIfStartsWith();
                case 4 -> findWordsByPrefix();
                case 5 -> listAllWords();
                case 6 -> deleteWord();
                case 0 -> {
                    System.out.println("Exit..");
                    return;
                }
                default -> {
                    System.out.println("Wrong input");
                }
            }
        }
    }

    public void printMenu(){
        System.out.println("============== Menu ==============");
        System.out.println("1. Enter new word");
        System.out.println("2. Check if Trie contains a word");
        System.out.println("3. Check if there are word with prefix");
        System.out.println("4. Find words that start with prefix");
        System.out.println("5. Show all words");
        System.out.println("6. Delete word");
        System.out.println("0. Exit");
    }

    public void insertWord(){
        System.out.print("Enter your word: ");
        String word;
        try {
            word = Validator.validateWord(scanner.nextLine());
            trie.insert(word);
            System.out.println("The word is inserted");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void containWord(){
        System.out.print("Enter your word: ");
        String word;
        try {
            word = Validator.validateWord(scanner.nextLine());
            trie.insert(word);
            boolean res = trie.contains(word);
            if (res){
                System.out.println("The word is in trie");
            } else {
                System.out.println("The word is not in trie");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void checkIfStartsWith(){
        System.out.print("Enter prefix: ");
        String pref;
        try {
            pref = Validator.validateWord(scanner.nextLine());
            boolean res = trie.startsWith(pref);
            if (res){
                System.out.println("There are words that start with " + pref);
            } else {
                System.out.println("No words start with " + pref);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

    }

    public void findWordsByPrefix(){
        System.out.print("Enter prefix");
        String pref;
        try {
            pref = Validator.validateWord(scanner.nextLine());
            Strings list = new Strings();
            list = trie.getByPrefix(pref);
            if(list.size() > 0){
                System.out.println("Words that start with " + pref + ":");
                System.out.println(list);
            } else{
                System.out.println("No words start with " + pref);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void listAllWords(){
        System.out.println("All-words list: ");

        Strings list = trie.listAllWords();
        System.out.println(list);
    }

    public void deleteWord(){
        System.out.print("Enter a word to delete: ");
        String word;
        try {
            word = Validator.validateWord(scanner.nextLine());
            trie.delete(word);
            System.out.println("Word " + word + " is deleted");
        } catch (Exception e){
            System.out.println("Error:" + e.getMessage());
        }
    }
}
