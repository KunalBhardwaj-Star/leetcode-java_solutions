class Solution {
    public int firstMatchingIndex(String s) {
        int r = s.length()-1;
        int l = 0;

        while(l <= r){
            if(s.charAt(l) == s.charAt(r))
                return l;

            l++;
            r--;
        }

        return -1;
    }
}