class Solution {
    public int longestConsecutive(int[] nums) {
        int max_length=0;
        Set<Integer> numSet = new HashSet<>();
        for(int i:nums) numSet.add(i);

        for(int i:nums){
    if(!numSet.contains(i-1)){
        int curr_length=1;
        while(numSet.contains(++i)){
            curr_length++;
        }
        max_length=Math.max(curr_length,max_length);
            }
        }
    return max_length;
    }
}
