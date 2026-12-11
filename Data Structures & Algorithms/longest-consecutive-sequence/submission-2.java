class Solution {
    public int longestConsecutive(int[] nums) {
        int max_seq=0;
        HashSet<Integer> set= new HashSet<>();

        for(int i: nums) set.add(i);

        for(int i=0; i<nums.length; i++){
            if(set.contains(nums[i]-1)) continue;
            int seq=0;
            int temp=nums[i];
            while(set.contains(temp++)){
                seq++;
            }

            max_seq=Math.max(max_seq,seq);
        }
        
        return max_seq;
    }
}
