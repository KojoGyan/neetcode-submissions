class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] prefix = new int[nums.length];
                int[] postfix = new int[nums.length];
        int preProduct=1,postProduct=1;
        for(int i=0,j=nums.length-1;i<nums.length;i++,j--){preProduct*=nums[i];
        postProduct*=nums[j];

        prefix[i]=preProduct;
        postfix[j]=postProduct;
        }
    int[] results= new int[nums.length];
        for(int i=0;i<nums.length;i++){
    if(i==0)results[i]=1*postfix[i+1];
    else if(i==nums.length-1)results[i]=prefix[i-1]*1;
    else results[i]=prefix[i-1]*postfix[i+1];}
        return results;
    }
}  
