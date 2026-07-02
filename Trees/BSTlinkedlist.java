import java.util.Stack;

// Node class
class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}

// BST class
class BST {

    // Insert into BST
    Node buildBST(Node root, int ele) {
        if (root == null) {
            return new Node(ele);
        }

        if (ele < root.data) {
            root.left = buildBST(root.left, ele);
        } else {
            root.right = buildBST(root.right, ele);
        }

        return root;
    }

    // Inorder Traversal
    void inorder(Node root) {
        if (root == null)
            return;

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    // Recursive Preorder Traversal
    void preorder(Node root) {
        if (root == null)
            return;

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    // Iterative Preorder Traversal
    void iterativePreorder(Node root) {
        if (root == null)
            return;

        Stack<Node> stack = new Stack<>();
        stack.push(root);

        while (!stack.isEmpty()) {
            Node current = stack.pop();
            System.out.print(current.data + " ");

            // Push right child first
            if (current.right != null) {
                stack.push(current.right);
            }

            // Push left child
            if (current.left != null) {
                stack.push(current.left);
            }
        }
    }

    // Recursive Search
    Node searchRecursively(Node root, int key) {
        if (root == null || root.data == key) {
            return root;
        }

        if (key < root.data) {
            return searchRecursively(root.left, key);
        }

        return searchRecursively(root.right, key);
    }

    // Find Minimum Value
    int minVal(Node root) {
        if (root == null)
            return -1;

        while (root.left != null) {
            root = root.left;
        }

        return root.data;
    }

    // Find Maximum Value
    int maxVal(Node root) {
        if (root == null)
            return -1;

        while (root.right != null) {
            root = root.right;
        }

        return root.data;
    }
}

// Main Class
public class BSTlinkedlist {

    public static void main(String[] args) {

        BST b = new BST();
        Node root = null;

        int[] elements = {10, 5, 25, 2, 7, 30};

        // Build BST
        for (int ele : elements) {
            root = b.buildBST(root, ele);
        }

        // Inorder Traversal
        System.out.print("Inorder Traversal: ");
        b.inorder(root);
        System.out.println();

        // Recursive Preorder Traversal
        System.out.print("Recursive Preorder Traversal: ");
        b.preorder(root);
        System.out.println();

        // Iterative Preorder Traversal
        System.out.print("Iterative Preorder Traversal: ");
        b.iterativePreorder(root);
        System.out.println();

        // Search
        int key = 7;
        Node result = b.searchRecursively(root, key);

        if (result != null) {
            System.out.println("Element Found: " + result.data);
        } else {
            System.out.println("Element Not Found");
        }

        // Minimum and Maximum
        System.out.println("Minimum Value: " + b.minVal(root));
        System.out.println("Maximum Value: " + b.maxVal(root));
    }
}