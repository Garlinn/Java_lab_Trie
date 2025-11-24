//package TrieActions;
//
//import TrieStructure.Trie;
//import TrieStructure.TrieNode;
//
//public class TrieActions {
//    public void insert(String string){
//        TrieNode current_node = root;
//
//        for (int i = 0; i < string.length(); i++){
//            if(current_node.kids[(int)string.charAt(i) - (int)'a'] == null){
//                current_node.kids[(int)string.charAt(i) - (int)'a'] = new TrieNode();
//            }
//            current_node = current_node.kids[(int)string.charAt(i) - (int)'a'];
//        }
//    }
//}
