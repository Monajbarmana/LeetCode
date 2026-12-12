class Solution {
    public int removeDuplicates(int[] nums) {
       if(nums.length==0){
        return 0;
       }
       int i=0;
    
        for(int c=0;c<nums.length-1;c++)
        if(nums[c]!=nums[c+1]){
            i++;
            nums[i]=nums[c+1];
        }
       return i+1;

    }}