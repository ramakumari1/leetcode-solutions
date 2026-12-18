class Solution{
    public void sortColors(int[] nums){
        int n=nums.length;
        int j=n-1;

        for(int i=0;i<n;i++){
            while(i<=j){
               if(nums[i]>nums[j]){
                 int temp=nums[j];
                 nums[j]=nums[i];
                 nums[i]=temp;
               }
               j--;
            }
            j=n-1;
        }
    }
        
        
}
