package index;

import java.util.*;

public class Trie {
    private final TrieNode root = new TrieNode();

    public void insert(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            node.children.putIfAbsent(c, new TrieNode());
            node = node.children.get(c);
        }
        node.end = true;
    }

    public List<String> autocomplete(String prefix) {
        TrieNode node = root;
        for (char c : prefix.toCharArray()) {
            if (!node.children.containsKey(c))
                return Collections.emptyList();
            node = node.children.get(c);
        }
        List<String> res = new ArrayList<>();
        dfs(node, new StringBuilder(prefix), res);
        return res;
    }

    private void dfs(TrieNode node, StringBuilder path, List<String> res) {
        if (node.end) res.add(path.toString());
        for (char c : node.children.keySet()) {
            path.append(c);
            dfs(node.children.get(c), path, res);
            path.deleteCharAt(path.length() - 1);
        }
    }
}
