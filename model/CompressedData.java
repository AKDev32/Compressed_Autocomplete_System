package model;

import compression.HuffmanNode;
import java.util.List;

public class CompressedData {
    public List<String> lzTokens;
    public String huffmanBits;
    public HuffmanNode tree;

    public CompressedData(List<String> lzTokens,
                          String huffmanBits,
                          HuffmanNode tree) {
        this.lzTokens = lzTokens;
        this.huffmanBits = huffmanBits;
        this.tree = tree;
    }
}
