class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character , Integer> freq = new HashMap<>();

        for(char ch : s.toCharArray()){
            freq.put(ch , freq.getOrDefault(ch , 0) + 1);
        }

        int ans = 0;

        while(freq.size() > k){
            int min = Integer.MAX_VALUE;
            char ch = 'a';

            for(char key : freq.keySet()){
                int val = freq.get(key);

                if(val < min){
                    min = val;
                    ch = key;
                }
            }

            freq.remove(ch);
            ans += min;
        }

        return ans;
    }
}