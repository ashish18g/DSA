package ashish.btech.dsa.lc.medium;

import ashish.btech.dsa.structures.TreeNode;

public class LC450 {

    public TreeNode findNode(TreeNode root, int key) {
        if (root == null || root.val == key) return root;
        if (root.val != key) {
            if (root.left != null) {
                TreeNode left = findNode(root.left, key);
                if (left != null) return left;
            }
            if (root.right != null) return findNode(root.right, key);
        }
        return null;
    }

    public TreeNode bubbleDown(TreeNode node) {
        int val = node.val;
        if (node.right != null) {
            node.val = node.right.val;
            node.right.val = val;
            return bubbleDown(node.right);
        } else if (node.left != null) {
            node.val = node.left.val;
            node.left.val = val;
            return bubbleDown(node.left);
        }
        return node;
    }

    public TreeNode deleteNode(TreeNode root, int key) {
        TreeNode node = bubbleDown(findNode(root, key));
        return root;
    }
}
