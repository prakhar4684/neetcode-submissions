class Solution {
    public int findMin(int[] nums) {
         int m=  1001;
         for(int i:nums)if(m>i)m=i;
         return m;
    }
}
