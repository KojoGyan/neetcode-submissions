class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] prefix = new int[nums.length];
        int[] postfix = new int[nums.length];
        int[] result = new int[nums.length];

        int preProd = 1, postProd = 1;
        for (int i = 0, j = nums.length - 1; i < nums.length; i++, j--) {
            preProd *= nums[i];
            postProd *= nums[j];

            prefix[i] = preProd;
            postfix[j] = postProd;
        }

        for (int i = 0; i < nums.length; i++) {
            if(i==0) result[i] = 1*postfix[i+1];
            else if (i==nums.length-1) result[i] = prefix[i-1]*1;
            else result[i] = prefix[i-1] * postfix[i+1];
        }
        return result;
    }
}
