package TrieStructure;

public class TrieNode {
    private TrieNode[] kids = new TrieNode[26];
    private boolean word = false;

    public boolean isWord() {
        return word;
    }

    public void setWord(boolean word) {
        this.word = word;
    }

    public TrieNode[] getKids() {
        return kids;
    }

}
