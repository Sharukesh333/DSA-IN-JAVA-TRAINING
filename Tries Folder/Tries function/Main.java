class TrieNode{
    TrieNode[] child = new TrieNode[26];
    boolean EOW;
}

public class Main {
    public static void insert(TrieNode root , String str){
        TrieNode temp = root ;
        for(int i =0 ; i<str.length();i++){
            char c = str.charAt(i);
            if(temp.child[c-'a'] == null){
                temp.child[c-'a'] = new TrieNode();
            }
            temp = temp.child[c - 'a'];
        }
        temp.EOW = true;
    }
    public static int countWords(TrieNode root){
        if(root == null){
            return 0;
        }
        int count = 0;
        if(root.EOW == true){
            count = 1;
        }
        for(int i=0 ; i< 26 ;i++){
            if(root.child[i] != null){
                count += countWords(root.child[i]);
            }
            
        }
        return count;
    }
    public static int countNodes(TrieNode root){
        if(root == null){
            return 0;
        }
        int count = 1;
        
        for(int i=0 ; i< 26 ;i++){
            if(root.child[i] != null){
                count += countNodes(root.child[i]);
            }
            
        }
        return count;
    }
    public static boolean search(TrieNode root , String str){
        TrieNode temp = root ;
        for(int i =0 ; i<str.length();i++){
            char c = str.charAt(i);
            if(temp.child[c-'a'] == null){
                return false;
            }
            temp = temp.child[c - 'a'];
        }
        if(temp.EOW == true){
            return true;
        }
        return false;
        
    }
    public static boolean startWith(TrieNode root , String str){
        TrieNode temp = root ;
        for(int i =0 ; i<str.length();i++){
            char c = str.charAt(i);
            if(temp.child[c-'a'] == null){
                return false;
            }
            temp = temp.child[c - 'a'];
        }
        return true;
        
    }
    public static void printAllWords(TrieNode root,String temp){
        if(root.EOW ==true){
            System.out.println(temp);
            return ;
        }
        for(int i=0;i<26;i++){
            if(root.child[i]!=null){
                printAllWords(root.child[i],temp+(char)('a'+i));
            }
        }
    }
    public static void autoWrite(TrieNode root,String prifix){
        TrieNode temp= root;
        for(int i=0;i<prifix.length();i++){
            char c=prifix.charAt(i);
            if(temp.child[c-'a']==null){
                System.out.println("gives prifix does not found in trie");
                return ;
            }
            temp = temp.child[c-'a'];
        }
        printAllWords(temp,prifix);
    }
    public static void main(String[] args){
        TrieNode root = new TrieNode();
        insert(root , "apple");
        insert(root , "application");
        insert(root , "apply");
        insert(root , "apps");
        insert(root , "approve");
        printAllWords(root,"");
        System.out.println("");
        autoWrite(root,"appl");
        System.out.println("");
        System.out.println("present : "+startWith(root,"app"));
        System.out.println("search : " + search(root,"apple"));
        System.out.println("No.of.words : "+ countWords(root));
        System.out.println("No.of.Nodes : "+countNodes(root));
        
        
    }
}