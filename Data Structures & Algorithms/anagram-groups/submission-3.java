class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map = new HashMap<>();

        for (String word: strs){
            char[] chWord = word.toCharArray();
            Arrays.sort(chWord);
            String sorted = String.valueOf(chWord);
            map.computeIfAbsent(sorted, k ->new ArrayList<>()).add(word);
        }
        return new ArrayList<>(map.values());
    }
}
