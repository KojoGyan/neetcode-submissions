class Solution {
    final String DELIMITER="#";
    public String encode(List<String> strs) {
        if(strs.isEmpty()) return "";
        String enStr = "";
        for (String i : strs){
            enStr+= i.length() + DELIMITER + i;
        }
        return enStr;
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int i=0,j=0;
        if (str.isEmpty()) return result;
        while (i<str.length()){
            while(!Character.toString(str.charAt(j)).equals(DELIMITER)){
                j++;
            }
            int len = Integer.parseInt(str.substring(i, j));
            result.add(str.substring(j+1, j+1+len));
            i=j+1+len;
            j=i;
        }
        return result;
    }
}
