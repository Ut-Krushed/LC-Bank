class Solution {
    public int height(TreeNode root){
        if(root==null ) return 0;
        return 1+ Math.max(height(root.left),height(root.right));
    }
    public void nthLevel(TreeNode root,int n,List<Integer> arr ){
        if(root==null) return ;
        if(n==1){
            arr.add(root.val);
            return;
        }
        nthLevel(root.left,n-1,arr);
        nthLevel(root.right,n-1,arr);
    }
    public void nthLevel2(TreeNode root,int n,List<Integer> arr ){
        if(root==null) return ;
        if(n==1){
            arr.add(root.val);
            return;
        }
        nthLevel2(root.right,n-1,arr);
        nthLevel2(root.left,n-1,arr);
    }
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
            int level= height(root);
            List<List<Integer>> ans= new ArrayList<>();
            for(int i=1;i<=level;i++){
                List<Integer> arr=new ArrayList<>();
                if(i%2==0) nthLevel2(root,i,arr);
                else nthLevel(root,i,arr);
                ans.add(arr);
            }
            return ans;
            
            // if(root == null) return new ArrayList<>();

            // Queue<TreeNode> q = new LinkedList<>();
            // q.add(root);

            // List<List<Integer>> ans = new ArrayList<>();
            // boolean toggle = false;

            // while(!q.isEmpty()) {
            //     int size = q.size();
            //     List<Integer> temp = new ArrayList<>();

            //     for(int i = 0; i < size; i++) {
            //         TreeNode node = q.poll();
            //         temp.add(node.val);

            //         if(node.left != null) q.add(node.left);
            //         if(node.right != null) q.add(node.right);
            //     }

            //     if(toggle) Collections.reverse(temp);
            //     toggle = !toggle;

            //     ans.add(temp);
            // }

            // return ans;

        
    }
}