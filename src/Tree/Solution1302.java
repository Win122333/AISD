package Tree;

public class Solution1302 {
    public int deepestLeavesSum(TreeNode root) {
        int mxLevel = findMaxLevel(root, 0);
        int[] summ = new int[1];
        dfs(root, summ, mxLevel, 0);
        return summ[0];
    }
    public int findMaxLevel(TreeNode node, int mxLevel) {
        if (isLeaf(node)) {
            return mxLevel;
        }
        int left = findMaxLevel(node.left, mxLevel+1);
        int right = findMaxLevel(node.right, mxLevel+1);
        return Math.max(mxLevel, Math.max(left, right));
    }
    private boolean isLeaf(TreeNode node) {
        return node != null && node.left == null && node.right == null;
    }
    public void dfs(TreeNode node, int[] summ, int needLevel, int currLevel) {
        if (isLeaf(node) && currLevel == needLevel) {
            summ[0] += node.val;
            return;
        }
        dfs(node.left, summ, needLevel, currLevel+1);
        dfs(node.right, summ, needLevel, currLevel+1);
    }
}
