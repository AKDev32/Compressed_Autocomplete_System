package compression;

import java.util.*;

public class HuffmanCodec {

    public static HuffmanNode buildTree(String data) {
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : data.toCharArray())
            freq.put(c, freq.getOrDefault(c, 0) + 1);

        PriorityQueue<HuffmanNode> pq = new PriorityQueue<>();
        for (var e : freq.entrySet())
            pq.add(new HuffmanNode(e.getKey(), e.getValue()));

        while (pq.size() > 1) {
            HuffmanNode a = pq.poll();
            HuffmanNode b = pq.poll();
            HuffmanNode parent = new HuffmanNode('\0', a.freq + b.freq);
            parent.left = a;
            parent.right = b;
            pq.add(parent);
        }
        return pq.poll();
    }

    public static void generateCodes(HuffmanNode node, String code,
                                     Map<Character, String> map) {
        if (node == null) return;
        if (node.isLeaf()) map.put(node.ch, code);
        generateCodes(node.left, code + "0", map);
        generateCodes(node.right, code + "1", map);
    }

    public static String encode(String text, Map<Character, String> map) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray())
            sb.append(map.get(c));
        return sb.toString();
    }

    public static String decode(String bits, HuffmanNode root) {
        StringBuilder out = new StringBuilder();
        HuffmanNode curr = root;

        for (char b : bits.toCharArray()) {
            curr = (b == '0') ? curr.left : curr.right;
            if (curr.isLeaf()) {
                out.append(curr.ch);
                curr = root;
            }
        }
        return out.toString();
    }
}
