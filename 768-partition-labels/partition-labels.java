class Solution {
    public List<Integer> partitionLabels(String s) {
       int[] last=new int[26];
       List<Integer>ans=new ArrayList<>();
       for(char i=0;i<s.length();i++){
        last[s.charAt(i)-'a']=i;
       } 
       int start=0;
       int end=0;
       for(int i=0;i<s.length();i++){
        end=Math.max(end,last[s.charAt(i)-'a']);
        if(end==i){
            ans.add(end-start+1);
            start=end+1;

        }
       }
       return ans;

    }
}