package trees.practice;

import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

// Interview Style V1 - All in same class - Keep it simple
public class Practice1Oct2026 {

    public static class Node {

        int data;
        Node left, right;

        public Node(int data) {
            this.data = data;
            left = null;
            right = null;
        }
    }

    public static class NodePair{

        Node leftNode;
        Node rightNode;

        public NodePair(Node left, Node rightNode) {
            this.leftNode = left;
            this.rightNode = rightNode;
        }
    }


    public static void main(String[] args) {
        System.out.println("Binary Tree Practice class");

        /*
               1
          2        3
        4   5
         */

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);

        System.out.println("Print PreOrder Traversal:");
        printPreorder(root);
        System.out.println("Print PreOrder Traversal(Iterative):");
        printPreorderIterative(root);

        System.out.println("\nPrint InOrder Traversal:");
        printInorder(root);
        System.out.println("Print InOrder Traversal(Iterative):");
        printInorderIterative(root);

        System.out.println("\nPrint PostOrder Traversal:");
        printPostOrder(root);

        System.out.println("\nPrint Level Order Traversal:");
        printLevelOrder(root);

        System.out.println("\nHeight of Binary Tree: " + getHeight(root));

        Node tree1 = new Node(1);
        tree1.left = new Node(2);
        tree1.right = new Node(3);
        tree1.left.left = new Node(4);

        Node tree2 = new Node(1);
        tree2.left = new Node(2);
        tree2.right = new Node(3);
        tree2.left.left = new Node(4);

        Node tree3 = new Node(1);
        tree3.left = new Node(2);
        tree3.right = new Node(3);
        tree3.left.left = new Node(4);
        tree3.left.right = new Node(5);

        System.out.println("\nAre both trees identical: " + isIdentical(tree1, tree2));
        System.out.println("Are both trees identical: " + isIdentical(tree1, tree3));

        System.out.println("\nDuplicate a tree");
        Node duplicateTree = duplicateTree(root);
        printLevelOrderV2(duplicateTree);

        System.out.println("\nNew Mirror Tree");
        Node mirror = newMirrorTree(root);
        printLevelOrderV2(mirror);

        System.out.println("\nMirror Tree Inplace");
        mirrorTree(duplicateTree);
        printLevelOrderV2(duplicateTree);

        System.out.println("\nMirror Tree Inplace Iterative");
        Node duplicateTree2 = duplicateTree(root);
        mirrorTreeIterative(duplicateTree2);

        Node isSymmetricTree = new Node(10);
        isSymmetricTree.left = new Node(5);
        isSymmetricTree.right = new Node(5);
        isSymmetricTree.left.left = new Node(2);
        isSymmetricTree.right.right = new Node(2);
        System.out.println("\nIs symmetric tree: " + isSymmetricTree(isSymmetricTree));
        System.out.println("\nIs symmetric tree Iterative: " + isSymmetricTreeIterative(isSymmetricTree));
        isSymmetricTree.right.right.left = new Node(3);
        System.out.println("Is symmetric tree: " + isSymmetricTree(isSymmetricTree));
        System.out.println("Is symmetric tree  Iterative: " + isSymmetricTreeIterative(isSymmetricTree));

        Node isBalancedTree = new Node(10);
        isBalancedTree.left = new Node(20);
        isBalancedTree.right = new Node(30);
        isBalancedTree.left.left = new Node(40);
        isBalancedTree.left.right = new Node(60);
        System.out.println("\nIs balanced Tree: " + isBalancedTree(isBalancedTree));

        Node isChildSumProperty = new Node(35);
        isChildSumProperty.left = new Node(20);
        isChildSumProperty.right = new Node(15);
        isChildSumProperty.left.left = new Node(15);
        isChildSumProperty.left.right = new Node(5);
        isChildSumProperty.right.left = new Node(10);
        isChildSumProperty.right.right = new Node(5);
        System.out.println("\nIs child sum property: " + isChildSumProperty(isChildSumProperty));


        Node kthLargestTree = new Node(10);
        kthLargestTree.left = new Node(2);
        kthLargestTree.right = new Node(11);
        kthLargestTree.left.left = new Node(1);
        kthLargestTree.left.right = new Node(5);
        kthLargestTree.left.right.left = new Node(3);
        kthLargestTree.left.right.right = new Node(6);
        kthLargestTree.left.right.left.right = new Node(4);

        int k = 7;

        System.out.println(kthLargestEle(kthLargestTree, k));
    }

    // <------------------==================== ********************************* ====================------------------>
    // TRAVERSALS
    private static void printPreorder(Node node) {
        if (node == null) {
            return;
        }

        System.out.println(node.data);
        printPreorder(node.left);
        printPreorder(node.right);
    }

    private static void printPreorderIterative(Node root) {
        if (root == null) {
            return;
        }

        Stack<Node> stack = new Stack<>();
        stack.push(root);
        Node cur;

        while (!stack.isEmpty()) {
            cur = stack.pop();

            while (cur != null) {
                if (cur.right != null) {
                    stack.push(cur.right);
                }

                System.out.println(cur.data);
                cur = cur.left;
            }
        }
    }

    private static void printInorder(Node node) {
        if (node == null) {
            return;
        }

        printInorder(node.left);
        System.out.println(node.data);
        printInorder(node.right);
    }

    private static void printInorderIterative(Node root) {
        if (root == null) {
            return;
        }

        Stack<Node> stack = new Stack<>();
        stack.push(root);
        Node cur = root.left;

       while (cur != null || !stack.isEmpty()) {

           while (cur != null) {
               stack.push(cur);
               cur = cur.left;
           }

           cur = stack.pop();
           System.out.println(cur.data);

           cur = cur.right;
       }

    }

    private static void printPostOrder(Node node) {
        if (node == null) {
            return;
        }

        printPostOrder(node.left);
        printPostOrder(node.right);
        System.out.println(node.data);
    }

    private static void printPostorderIterative(Node root) {
        if (root == null) {
            return;
        }

        List<Node> list = new LinkedList<>();
    }

    private static void printLevelOrder(Node node) {
        if (node == null) {
            return;
        }

        var queue = new LinkedList<Node>();
        queue.add(node);
        Node cur;

        while (!queue.isEmpty()) {
            cur = queue.remove();
            System.out.println(cur.data);

            if (cur.left != null) {
                queue.add(cur.left);
            }
            if (cur.right != null) {
                queue.add(cur.right);
            }
        }
    }

    private static void printLevelOrderV2(Node node) {

        if (null == node) {
            return;
        }

        Node cur;
        List<Node> queue = new LinkedList<>();
        queue.add(node);

        while (!queue.isEmpty()) {
            int width = queue.size();

            for (int i = 0; i < width; i++) {
                cur = queue.removeFirst();
                System.out.print(cur.data + " ");

                if (cur.left != null) {
                    queue.add(cur.left);
                }

                if (cur.right != null) {
                    queue.add(cur.right);
                }
            }

            System.out.println();
        }
    }

    // <------------------==================== ********************************* ====================------------------>
    // VIEWS

    // <------------------==================== ********************************* ====================------------------>
    // EASY
    // 1. Find height
    public static int getHeight(Node node) {

        if (node == null) {
            return 0;
        }

        int leftHeight = getHeight(node.left);
        int rightHeight = getHeight(node.right);

        return Math.max(leftHeight, rightHeight) + 1;
    }

    // Check if Two Trees are Identical
    public static boolean isIdentical(Node node1, Node node2) {

        if (node1 == null && node2 == null)
            return true;

        if (node1 == null || node2 == null) {
            return false;
        }

        return node1.data == node2.data && isIdentical(node1.left, node2.left) && isIdentical(node1.right, node2.right);
    }

    public static Node duplicateTree(Node node) {
        if (null == node) {
            return null;
        }

        Node duplicate = new Node(node.data);
        duplicate.left = duplicateTree(node.left);
        duplicate.right = duplicateTree(node.right);

        return duplicate;
    }

    // Invert Binary Tree - Change to Mirror Tree -- Create a new mirror tree
    public static Node newMirrorTree(Node node) {

        if (null == node) {
            return null;
        }

        Node mirror = new Node(node.data);
        mirror.left = newMirrorTree(node.right);
        mirror.right = newMirrorTree(node.left);

        return mirror;
    }

    // Invert Binary Tree - Change to Mirror Tree -- Inplace conversion
    public static void mirrorTree(Node node) {

        if (null == node) {
            return;
        }

        mirrorTree(node.left);
        mirrorTree(node.right);

        Node temp = node.left;
        node.left = node.right;
        node.right = temp;
    }

    // Invert Binary Tree - Change to Mirror Tree -- Inplace conversion -- Iterative
    public static void mirrorTreeIterative(Node node) {

        if (null == node) {
            return;
        }

        Node cur;
        List<Node> queue = new LinkedList<>();
        queue.add(node);

        while (!queue.isEmpty()) {
            cur = queue.removeFirst();

            if (cur.left != null) {
                queue.add(cur.left);
            }

            if (cur.right != null) {
                queue.add(cur.right);
            }

            Node temp = cur.left;
            cur.left = cur.right;
            cur.right = temp;
        }

        printLevelOrderV2(node);
    }

    // Symmetric Tree
    private static boolean isSymmetricTreeUtil(Node node1, Node node2) {

        if (node1 == null && node2 == null) {
            return true;
        }

        if (node1 == null || node2 == null) {
            return false;
        }

        return (node1.data == node2.data)
                && isSymmetricTreeUtil(node1.left, node2.right)
                && isSymmetricTreeUtil(node1.right, node2.left);
    }

    public static boolean isSymmetricTree(Node node) {

        if (node == null) {
            return true;
        }

        if (node.left == null && node.right == null) {
            return true;
        }

        if (node.left == null || node.right == null) {
            return false;
        }

        return isSymmetricTreeUtil(node.left, node.right);
    }

    public static boolean isSymmetricTreeIterative(Node node) {

        if (null == node) {
            return true;
        }

        if (node.left == null && node.right == null) {
            return true;
        }

        if (node.left == null || node.right == null) {
            return false;
        }

        NodePair cur;
        List<NodePair> queue = new LinkedList<>();
        queue.add(new NodePair(node.left, node.right));

        while (!queue.isEmpty()) {
            cur = queue.removeFirst();

            if (cur.leftNode == null && cur.rightNode == null) {
                continue;
            }

            if (cur.leftNode == null || cur.rightNode == null) {
                return false;
            }

            if (cur.leftNode.data != cur.rightNode.data) {
                return false;
            }

            queue.add(new NodePair(cur.leftNode.left, cur.rightNode.right));
            queue.add(new NodePair(cur.leftNode.right, cur.rightNode.left));
        }

        return true;
    }

    // Balanced Binary Tree or Not
    public static boolean isBalancedTree(Node node) {

        if (null == node) {
            return true;
        }

        boolean isLeftBalanced = isBalancedTree(node.left);
        boolean isRightBalanced = isBalancedTree(node.right);

        int leftHeight = getHeight(node.left);
        int rightHeight = getHeight(node.right);

        return (Math.abs(leftHeight - rightHeight ) <= 1)
                && isLeftBalanced
                && isRightBalanced;
    }

    // Children Sum in a Binary Tree
    public static boolean isChildSumProperty(Node node) {

        if (null == node) {
            return true;
        }

        Node cur;
        List<Node> queue = new LinkedList<>();
        queue.add(node);

        while (!queue.isEmpty()) {
            cur = queue.removeFirst();

            boolean isLeafNode = cur.left == null && cur.right == null;
            if (isLeafNode) {
                continue;
            }

            int leftSum = cur.left != null ? cur.left.data : 0;
            int rightSum = cur.right != null ? cur.right.data : 0;

            if (cur.data != (leftSum + rightSum)) {
                return false;
            }

            if (cur.left != null) {
                queue.add(cur.left);
            }
            if (cur.right != null) {
                queue.add(cur.right);
            }
        }

        return true;
    }


    private static int kthLargestEleUtil(Node node, int k, int[] cnt) {

        // Base case, nothing to be found
        if (null == node) {
            return -1;
        }

        // Since it is a BST, search in right subtree first
        int right = kthLargestEleUtil(node.right, k, cnt);

        // If the kth largest element is already found in recursive method, return it as is.
        if (right != -1) { // not equals means, the kth largest element is found in recursive method
            return right;
        }

        // If not found, keep incrementing counter
        cnt[0]++;

        // If counter = k, the kth largest element is found, return it.
        if (cnt[0] == k) {
            return node.data;
        }

        // if not in right subtree, find in left subtree
        return kthLargestEleUtil(node.left, k, cnt);


    }

    public static int kthLargestEle(Node node, int k) {

        if (null == node) {
            return -1;
        }

        int[] cnt = new int[1];

        return kthLargestEleUtil(node, k, cnt);
    }

		/*
		EASY
		Array to BST
		Nodes at given distance
		Inorder Successor in BST
		Balance a BST

		MEDIUM
		Diameter of Tree
		Check if Subtree
		Check for BST
		Single Valued Subtree
		Unique BSTs
		Zigzag Tree Traversal
		Vertical Traversal
		Boundary Traversal
		Tree from Preorder and Inorder Traversal
		BST from preorder traversal
		Minimum distance between two nodes
		Maximum sum leaf to root path
		Odd Even Level Difference
		Lowest Common Ancestor of a Binary Tree
		Ancestors in Binary Tree
		Remove BST keys outside the given range
		Pair with given target in BST
		BST to greater sum tree
		Maximum sum of non adjacent
		Largest BST in a Binary Tree
		Extreme nodes in alternate order
		Connect nodes at same level
		Isomorphic

		HARD
		Maximum sum path between two leaves
		K-Sum Paths
		Burn Binary Tree
		 */
}
