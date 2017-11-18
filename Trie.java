import java.util.HashMap;
import java.util.Map;

public final class Trie {
    private static final class Node {
        final Map<Character, Node> children = new HashMap<>();
        boolean isWord;
    }

    private final Node root = new Node();

    public void insert(String word) {
        Node node = root;
        for (int i = 0; i < word.length(); i++) {
            node = node.children.computeIfAbsent(word.charAt(i), key -> new Node());
        }
        node.isWord = true;
    }

    public boolean contains(String word) {
        Node node = follow(word);
        return node != null && node.isWord;
    }

    public boolean startsWith(String prefix) {
        Node node = follow(prefix);
        return node != null && (node.isWord || !node.children.isEmpty());
    }

    private Node follow(String text) {
        Node node = root;
        for (int i = 0; i < text.length(); i++) {
            node = node.children.get(text.charAt(i));
            if (node == null) break;
        }
        return node;
    }

    public static void main(String[] args) {
        Trie trie = new Trie();
        trie.insert("apple");
        trie.insert("apply");
        System.out.println(trie.startsWith("app"));
        System.out.println(trie.contains("app"));
        trie.insert("app");
        System.out.println(trie.contains("app"));
        System.out.println(trie.contains("apple"));
    }
}
