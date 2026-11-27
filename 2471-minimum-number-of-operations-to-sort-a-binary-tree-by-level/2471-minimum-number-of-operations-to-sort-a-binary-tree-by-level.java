class Solution {
    public int minimumOperations(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        int c = 0;
        while (!q.isEmpty()) {
            int n = q.size();
            List<Integer> list = new ArrayList<>();
            while (n > 0) {
                TreeNode node = q.poll();
                list.add(node.val);
                if (node.left != null)
                    q.offer(node.left);
                if (node.right != null)
                    q.offer(node.right);
                n--;
            }
            c += minSwaps(list);
        }
        return c;
    }
    public static int minSwaps(List<Integer> list) {
        int n = list.size();
        int swaps = 0;
        List<Integer> sorted = new ArrayList<>(list);
        Collections.sort(sorted);
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            map.put(list.get(i), i);
        }
        for (int i = 0; i < n; i++) {
            if (list.get(i).equals(sorted.get(i))) continue;
            int j = map.get(sorted.get(i));
            map.put(list.get(i), j);
            map.put(sorted.get(i), i);
            Collections.swap(list, i, j);
            swaps++;
        }
        return swaps;
    }
}
