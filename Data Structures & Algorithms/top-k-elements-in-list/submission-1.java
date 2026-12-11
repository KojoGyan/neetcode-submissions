class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> count= new HashMap<>();
        for(int i: nums){
            count.merge(i, 1,Integer::sum);
        }

        List<Integer>[] bucket = new List[nums.length + 1];

        for (int i=0; i<bucket.length;i++){
            bucket[i]=new ArrayList<>();
        }

        count.forEach((key, val) -> bucket[val].add(key));

        int[] res=new int[k];

        for (int i=bucket.length-1, j=0;i>0;i--){
            if(bucket[i].isEmpty()) continue;
            for (int l: bucket[i]){
                if(j>=k) break;
                res[j]=l;
                j++;
            }
            if(j>=k) break;
        }

        return res;
    }
}
