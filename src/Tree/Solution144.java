package Tree;

import java.util.ArrayList;
import java.util.List;

public class Solution144 {
    //144. Binary Tree Preorder Traversal
    //Given the root of a binary tree, return the preorder traversal of its nodes' values.
    //Input: root = [1,null,2,3]
    //Output: [1,2,3]

    //time O(n) - пробегаем все ноды
    //mem O(h) - высота дерева, в худшем случае h == n

    private static void preorder (TreeNode node, List<Integer> answer) {
        if (node == null) {
            return;
        }
        answer.add(node.val);
        preorder(node.left, answer);
        preorder(node.right, answer);
    }

    public static List<Integer> preorderTraversal (TreeNode root) {
        List<Integer> ans = new ArrayList<Integer>();
        preorder(root, ans);
        return ans;
    }
}
