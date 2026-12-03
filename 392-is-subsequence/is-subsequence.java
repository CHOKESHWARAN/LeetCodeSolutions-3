class Solution {
    public boolean isSubsequence(String s, String t) {
        int s1=s.length();
       int t1=t.length();
        int a=0;
       
        int b=0;
        while(a<s1&&b<t1){
            if(s.charAt(a)==t.charAt(b)){
                a++;
               
            }
            b++;
        }
        if(a==s1)
          return true;

        return false;

        
    }
}