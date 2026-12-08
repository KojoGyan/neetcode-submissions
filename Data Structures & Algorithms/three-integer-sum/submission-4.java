class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result=new ArrayList<List<Integer>>();
        for(int i=0;i<nums.length;i++){
                if(i !=0 && nums[i]==nums[i-1]) continue;
                int j=i+1, k=nums.length-1;
                while(j<k){
                    if(nums[i]+nums[j]+nums[k]<0) j++;
                    else if(nums[i]+nums[j]+nums[k]>0) k--;
                    else{
            List<Integer> match = new ArrayList<>(List.of(nums[i], nums[j],nums[k]));
            j++;k--;
                        if (result.contains(match))continue;
    result.add(match);
                    }
                } 
        }
        return result;
    }
}
