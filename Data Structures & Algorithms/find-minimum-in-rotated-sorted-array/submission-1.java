class Solution {
    public int findMin(int[] nums) {
         int i=0,j=nums.length -1;
         int m=(i+j)/2;
         while(i< j){
              m=(i+j)/2;
            if(nums[j]<nums[m]){
                 i=m+1; 
            }else 
            {
                j=m;
            }
         }
        return nums[i];
    }
}
