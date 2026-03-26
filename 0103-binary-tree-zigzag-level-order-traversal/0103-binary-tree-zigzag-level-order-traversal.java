

class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        if(root == null) return new ArrayList<>();

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        List<List<Integer>> ans = new ArrayList<>();
        boolean toggle = false;

        while(!q.isEmpty()) {
            int size = q.size();
            List<Integer> temp = new ArrayList<>();

            for(int i = 0; i < size; i++) {
                TreeNode node = q.poll();
                temp.add(node.val);

                if(node.left != null) q.add(node.left);
                if(node.right != null) q.add(node.right);
            }

            if(toggle) Collections.reverse(temp);
            toggle = !toggle;

            ans.add(temp);
        }

        return ans;
    }
}