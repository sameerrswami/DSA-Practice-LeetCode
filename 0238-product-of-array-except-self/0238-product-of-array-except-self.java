class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n]; // answer array
        int[] pai = new int[n]; // product after ith index
        pai[n-1]=nums[n-1];
        for(int i=n-2;i>=0;i--){
            pai[i] = pai[i+1]*nums[i];   // product of the i+1 index of product after ith index and of that index of nums
        }
        ans[0] = pai[1];
        int pti = nums[0]; // product till ith index
        for(int i=1;i<n-1;i++){
            ans[i] = pti * pai[i+1];   // we are getting the product of indexes till that ith index and after that ith index
            pti = pti * nums[i];
        }
        ans[n-1] = pti;
        return ans;
    }
}