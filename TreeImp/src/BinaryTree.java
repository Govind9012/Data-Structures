import java.sql.SQLOutput;
import java.util.*;

public class BinaryTree {
    Node root;
    List<String> yes = new ArrayList<>(List.of("Yes", "yes", "YES"));
    class Node{
        int value;
        Node left;
        Node right;
        public Node(int value) {
            this.value = value;
            left = right = null;
        }
    }

    public void insert(Scanner sc) {
        System.out.println("Insert root");
        int value = sc.nextInt();
        root = new Node(value);
        insert(sc, root);
    }

    private void insert(Scanner sc, Node root) {
        System.out.println("Want to Insert in left of " + root.value + " ? yes or no");
        String left = sc.next();
        if(yes.contains(left)) {
            System.out.println("Enter the value");
            root.left = new Node(sc.nextInt());
            insert(sc, root.left);
        }

        System.out.println("Want to insert in right of " + root.value + " ? yes or no");
        String right = sc.next();
        if(yes.contains(right)) {
            System.out.println("Enter value");
            root.right = new Node(sc.nextInt());
            insert(sc, root.right);
        }
    }

    public void display() {
        display(root);
    }
    private void display(Node node) {
        if(node == null) return;
        System.out.println(node.value);
        display(node.left);
        display(node.right);
    }
}

class BinaryTreeImp {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        BinaryTree BT = new BinaryTree();
        BT.insert(sc);
        BT.display();
    }
}
