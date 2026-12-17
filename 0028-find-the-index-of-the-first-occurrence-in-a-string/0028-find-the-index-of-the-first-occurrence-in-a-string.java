class Solution {
    public int strStr(String h, String n) {
        int i=0;
        while(!h.isEmpty()){
            if(h.startsWith(n))return i;
            h=h.substring(1);
            i++;
        }
        return -1;
    }
}