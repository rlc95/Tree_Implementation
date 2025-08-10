
public class Main {

    public static void main(String[] arg){

        int value[] = {1,2,3,4,5,6,7};
        
        Tree tree = new Tree();

        for(int n : value){
            tree.insert(n);
        }

        tree.preorder();

    }

}