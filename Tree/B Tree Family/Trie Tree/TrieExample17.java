class TrieNode {
    TrieNode[] children;
    boolean isEndOfWord;

    TrieNode() {
        children = new TrieNode[26]; // a-z
        isEndOfWord = false;
    }
}

public class TrieExample17 {

    static TrieNode root = new TrieNode();

    // Insert word
    static void insert(String word) {
        TrieNode current = root;

        for (char ch : word.toCharArray()) {
            int index = ch - 'a';

            if (current.children[index] == null) {
                current.children[index] = new TrieNode();
            }

            current = current.children[index];
        }

        current.isEndOfWord = true;
    }

    // Search full word
    static boolean search(String word) {
        TrieNode current = root;

        for (char ch : word.toCharArray()) {
            int index = ch - 'a';

            if (current.children[index] == null)
                return false;

            current = current.children[index];
        }

        return current.isEndOfWord;
    }

    // Prefix search
    static boolean startsWith(String prefix) {
        TrieNode current = root;

        for (char ch : prefix.toCharArray()) {
            int index = ch - 'a';

            if (current.children[index] == null)
                return false;

            current = current.children[index];
        }

        return true;
    }

    public static void main(String[] args) {

        insert("cat");
        insert("car");
        insert("dog");

        System.out.println("Search 'cat': " + search("cat"));
        System.out.println("Search 'cap': " + search("cap"));

        System.out.println("StartsWith 'ca': " + startsWith("ca"));
        System.out.println("StartsWith 'do': " + startsWith("do"));
    }
}