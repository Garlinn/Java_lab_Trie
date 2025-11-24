package TrieStructure;

import Utils.Strings;

public class Trie {
    private final TrieNode root = new TrieNode();

    public void insert(String string){

        TrieNode current = root;

        for (int i = 0; i < string.length(); i++){
            int index = string.charAt(i) - 'a';

            if (current.getKids()[index] == null){
                current.getKids()[index] = new TrieNode();
            }
            current = current.getKids()[index];
        }
        current.setWord(true);
    }

    public boolean contains(String string){
        TrieNode current = root;

        for (int i = 0; i < string.length(); i++){
            int index = string.charAt(i) - 'a';

            if (current.getKids()[index] == null){
                return false;
            }
            current = current.getKids()[index];
        }
        return current.isWord();
    }

    public boolean startsWith(String prefix){
        TrieNode current = root;

        for (int i = 0; i < prefix.length(); i++){
            int index = prefix.charAt(i) - 'a';

            if (current.getKids()[index] == null){
                return false;
            }
            current = current.getKids()[index];
        }
        return true;
    }

    public Strings getByPrefix(String prefix){
        TrieNode current = root;

        for (int i = 0; i < prefix.length(); i++){
            int index = prefix.charAt(i) - 'a';

            if (current.getKids()[index] == null){
                return new Strings();
            }
            current = current.getKids()[index];
        }

        Strings result = new Strings();

        collectWords(current, prefix, result);

        return result;
    }

    private void collectWords(TrieNode node, String currentWord, Strings result){
        if (node.isWord()){
            result.add(currentWord);
        }

        TrieNode[] kids = node.getKids();

        for (int i = 0; i < 26; i++){
            if (kids[i] != null){
                char nextChar = (char) ('a' + i);
                collectWords(kids[i], currentWord + nextChar, result);
            }
        }
    }

    public Strings listAllWords(){
        Strings wordsList = new Strings();
        collectWords(root,"",wordsList);
        return wordsList;
    }

    public boolean delete(String word) {
        return delete(root, word, 0);
    }

    private boolean delete(TrieNode node, String word, int depth) {
        if (node == null) {
            return false;
        }

        if (depth == word.length()) {
            if (!node.isWord()) {
                return false;
            }

            node.setWord(false);
            return noChildren(node);
        }

        int ind = word.charAt(depth) - 'a';
        TrieNode child = node.getKids()[ind];

        if (child == null) {
            return false;
        }

        boolean shouldDeleteChild = delete(child, word, depth + 1);

        if (shouldDeleteChild) {
            node.getKids()[ind] = null;

            return !node.isWord() && noChildren(node);
        }

        return false;
    }

    private boolean noChildren(TrieNode node) {
        for (TrieNode n : node.getKids())
            if (n != null) {
                return false;
            }
        return true;
    }
}
