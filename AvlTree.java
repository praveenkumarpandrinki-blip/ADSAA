
import java.util.Scanner;

// Node class
class Node {
    int data;
    int height;
    Node left;
    Node right;

    public Node(int data) {
        this.data = data;
        this.height = 0;
        left = right = null;
    }
}

// AVL Tree class
class AVLTree {

    private Node root;

    // Get height
    private int height(Node node) {
        return (node == null) ? -1 : node.height;
    }

    // Get maximum
    private int max(int a, int b) {
        return (a > b) ? a : b;
    }

    // Public insert method
    public void insert(int value) {
        root = insert(root, value);
    }

    // Recursive insert
    private Node insert(Node node, int value) {

        if (node == null)
            return new Node(value);

        if (value < node.data) {

            node.left = insert(node.left, value);

            if (height(node.left) - height(node.right) == 2) {

                if (value < node.left.data)
                    node = rotateWithLeftChild(node);      // LL case
                else
                    node = doubleWithLeftChild(node);      // LR case
            }
        }

        else if (value > node.data) {

            node.right = insert(node.right, value);

            if (height(node.right) - height(node.left) == 2) {

                if (value > node.right.data)
                    node = rotateWithRightChild(node);     // RR case
                else
                    node = doubleWithRightChild(node);     // RL case
            }
        }

        else {
            System.out.println("Duplicate values not allowed!");
        }

        node.height = max(height(node.left), height(node.right)) + 1;

        return node;
    }

    // LL Rotation
    private Node rotateWithLeftChild(Node k2) {

        Node k1 = k2.left;
        k2.left = k1.right;
        k1.right = k2;

        k2.height = max(height(k2.left), height(k2.right)) + 1;
        k1.height = max(height(k1.left), height(k1.right)) + 1;

        return k1;
    }

    // RR Rotation
    private Node rotateWithRightChild(Node k1) {

        Node k2 = k1.right;
        k1.right = k2.left;
        k2.left = k1;

        k1.height = max(height(k1.left), height(k1.right)) + 1;
        k2.height = max(height(k2.left), height(k2.right)) + 1;

        return k2;
    }

    // LR Rotation
    private Node doubleWithLeftChild(Node k3) {

        k3.left = rotateWithRightChild(k3.left);
        return rotateWithLeftChild(k3);
    }

    // RL Rotation
    private Node doubleWithRightChild(Node k1) {

        k1.right = rotateWithLeftChild(k1.right);
        return rotateWithRightChild(k1);
    }

    // Inorder traversal
    public void inorder() {
        inorder(root);
        System.out.println();
    }

    private void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.data + " ");
            inorder(node.right);
        }
    }

    // Search
    public void search(int key) {
        if (search(root, key))
            System.out.println("Key found!");
        else
            System.out.println("Key not found!");
    }

    private boolean search(Node node, int key) {

        if (node == null)
            return false;

        if (key == node.data)
            return true;

        if (key < node.data)
            return search(node.left, key);
        else
            return search(node.right, key);
    }
}

// Main class
public class AvlTree {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AVLTree tree = new AVLTree();

        while (true) {

            System.out.println("\n1. Insert");
            System.out.println("2. Search");
            System.out.println("3. Inorder Traversal");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter value to insert: ");
                    int value = sc.nextInt();
                    tree.insert(value);
                    break;

                case 2:
                    System.out.print("Enter value to search: ");
                    int key = sc.nextInt();
                    tree.search(key);
                    break;

                case 3:
                    System.out.println("Inorder Traversal:");
                    tree.inorder();
                    break;

                case 4:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
