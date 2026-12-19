class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int k=0;
        for(String word:words){
            if(!s.startsWith(word,k)){
             return false;
            }
            k+=word.length();
            if(k==s.length()){
              return true;
            }
          
        }
        return false;
    }
}