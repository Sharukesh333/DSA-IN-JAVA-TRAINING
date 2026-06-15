class Solution {
    public int findDuplicate(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++){
           if(nums[i]<=n-1){
             nums[nums[i]]=nums[nums[i]]+(n+1);
           }else{
            nums[nums[i]%(n+1)]=nums[nums[i]%(n+1)]+(n+1);
           }
        }
        int max=nums[0];
        int ind=0;
        for(int i=1;i<n;i++){
            if(nums[i]>max){
                max=nums[i];
                ind=i;
            }
        }
        return ind;
    }
}
//Method 2
class Solution {
    public int findDuplicate(int[] nums) {
        int slow=0;
        int fast=0;
        while(true){
            fast=nums[fast];
            fast=nums[fast];
            slow=nums[slow];
            if(slow==fast){
                break;
            }
        }
        slow =0;
        while(fast!=slow){
            fast=nums[fast];
            slow=nums[slow];
        }
        return fast;
    }
}