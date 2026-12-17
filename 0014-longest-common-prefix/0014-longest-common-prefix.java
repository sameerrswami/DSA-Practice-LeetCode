class Solution {
    public String longestCommonPrefix(String[] strs) {
        String lcp = strs[0];
        for(String s:strs){
            while(!s.startsWith(lcp)){
                lcp=lcp.substring(0,lcp.length()-1);
                if(lcp=="") return "";
            }
        }
        return lcp;
    }
}