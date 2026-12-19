class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int w = words.length;
        int k = 0;
        for(int i = 0; i < w; i++){
            int len = words[i].length();
            for(int j = 0; j < len; j++){
                if(k < n && (s.charAt(k) == words[i].charAt(j))){
                    k++;
                }
                else return false;
            }
            if(k == n) return true;
        }
        return false;
    }
}