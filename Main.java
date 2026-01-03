import index.Trie;
import storage.FileStore;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // 1️⃣ Create Trie
        Trie trie = new Trie();

        // 2️⃣ Load words from file and build Trie
        List<String> words = FileStore.loadWords();
        for (String word : words) {
            if (!word.isBlank()) {
                trie.insert(word.toLowerCase());
            }
        }

        // 3️⃣ User interaction
        Scanner sc = new Scanner(System.in);

        // ADD WORD
        System.out.print("Enter word to add (or press Enter to skip): ");
        String newWord = sc.nextLine().trim().toLowerCase();

        if (!newWord.isEmpty()) {
            FileStore.saveWord(newWord);
            trie.insert(newWord);
            System.out.println("Word saved successfully.\n");
        }

        // SEARCH PREFIX
        System.out.print("Prefix: ");
        String prefix = sc.nextLine().trim().toLowerCase();

        List<String> results = trie.autocomplete(prefix);

        // OUTPUT
        if (results.isEmpty()) {
            System.out.println("No suggestions.");
        } else {
            results.forEach(w -> System.out.println("→ " + w));
        }
    }
}
