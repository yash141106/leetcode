class Solution {
    public int search(int[] nums, int target) {
        int s= 0;
        int e= nums.length-1;
        return bi(nums,target,s,e);
    }
    int bi(int[] nums,int target,int s,int e){
        if(s>e){
            return -1;
        }
        int m = s + (e-s)/2;
        if(nums[m]== target){
            return m;
        }
        else if(nums[m]>target){
            return bi(nums,target,s,m-1);
        }
        else{
            return bi(nums,target,m+1,e);
        }
    }
}