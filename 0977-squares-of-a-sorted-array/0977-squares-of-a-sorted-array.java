class Solution {
    public int[] sortedSquares(int[] nums)
     {
      int sqr = 0;
      int[] ans = new int[nums.length];
      for(int i = 0; i<nums.length;i++)
      {
        sqr = nums[i]*nums[i];
        ans[i]= sqr;
      }
      Arrays.sort(ans);
      return ans;
    }
}
