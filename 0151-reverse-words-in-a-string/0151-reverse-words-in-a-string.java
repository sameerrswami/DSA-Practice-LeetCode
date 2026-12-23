class Solution {
    public String reverseWords(String s) {
        List<String> list= new ArrayList<>();
        String str="";
        String ans="";
        for(char c:s.toCharArray()){
            if(c==' '){
                if(str=="")continue;
                else{
                    ans=str+" "+ans;
                    str="";
                }
            }
            else{
                str+=c;
            }
        }
        ans=str+" "+ans;
        while(ans.charAt(0)==' ') ans = ans.substring(1);
        while(ans.charAt(ans.length()-1)==' ') ans = ans.substring(0,ans.length()-1);
        return ans;
    }
}