class Solution {
    public int singleNonDuplicate(int[] nums) {
        {
        int low=1;
        int high=nums.length-2;
        if(nums.length==1) return nums[0];  //Case for Single element Array, example: int[] arr={1};
        if(nums[0]!=nums[1]) return nums[0]; // Checking The First Case
        if(nums[nums.length-1]!=nums[nums.length-2]) return nums[nums.length-1]; //Checking the Last Case
        while(low <= high){
            int mid=(low+high)/2;
            if(nums[mid]!=nums[mid+1] && nums[mid]!=nums[mid-1]) return nums[mid];
            if((mid%2==1 && nums[mid]==nums[mid-1]) || (mid%2==0 && nums[mid]==nums[mid+1])) low=mid+1; 
            else high=mid-1;
          }
        }
        return -1;
    }
}
