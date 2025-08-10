class Node {

    int data;
    Node left;
    Node right;

    public Node(int data) {
        this.data = data;
    }

    
    
}

public class Tree {

    Node root;

    public void insert(int data) {
        root = insertData(root, data);
    }

    public Node insertData(Node root, int data){

        if(root == null){
            root = new Node(data);
        }else if(data < root.data){
            root.left = insertData(root.left, data);
        }else if(data > root.data){
            root.right = insertData(root.right, data);
        }

        return root;

    }

    public void preorder(){
        preorderData(root);
    }

    public void preorderData(Node root){

        if(root != null){
            System.out.print(root.data+" ");
            preorderData(root.left);
            preorderData(root.right);
        }


    }
    

}
