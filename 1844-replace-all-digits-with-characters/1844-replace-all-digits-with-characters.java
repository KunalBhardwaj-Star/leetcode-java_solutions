class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();

        for(int i = 0 ; i < s.length() ; i++){
            char ch = s.charAt(i);
            if(ch >= 'a' && ch <= 'z')
                sb.append(ch);

            else{
                char prev = (char)(s.charAt(i-1) + (ch - '0'));
                sb.append(prev);
            }
        }

        return sb.toString();
    }
}