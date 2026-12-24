class Solution {
    public int missingNumber(int[] nums) {
        // long n = nums.length;
        // long sum = n*(n+1)/2;
        // long asum = 0;
        // for(int i = 0 ; i<n ; i++)
        // {
        //     asum = asum + nums[i];
        // }
        // return (int)(sum-asum);
        int n = nums.length;
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0; i<n ; i++)
        {
            set.add(nums[i]);
        }
        for(int i = 0; i<=n ; i++)
        {
            if(!set.contains(i)) return i;
        }
        return -1;
        
    }
}