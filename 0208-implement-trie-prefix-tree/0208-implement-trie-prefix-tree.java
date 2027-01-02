class Trie {
    private static class Node {
        Node[] children = new Node[26];
        boolean isEnd;
    }
    private final Node root = new Node();
    public Trie() {
    }
    
    public void insert(String word) {
        Node node =root;
        for(char ch:word.toCharArray()){
            int i=ch-'a';
            if(node.children[i] == null){
                node.children[i] = new Node();
            }
            node = node.children[i];
        }
        node.isEnd=true;
    }
    
    public boolean search(String word) {
        Node node =root;
        for(char ch:word.toCharArray()){
            int i=ch-'a';
            if(node.children[i]==null) return false;
            node=node.children[i];
        }
        return node.isEnd;
    }
    
    public boolean startsWith(String word) {
        Node node =root;
        for(char ch:word.toCharArray()){
            int i=ch-'a';
            if(node.children[i]==null) return false;
            node=node.children[i];
        }
        return true;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */