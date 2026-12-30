class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String , Integer> freq = new HashMap <>();

        for(String curr : arr){
            freq.put(curr , freq.getOrDefault(curr , 0) + 1);
        }

        for(String curr : arr){
            if(freq.get(curr) == 1)
                k--;

            if(k == 0)
                return curr;
        }

        return "";


    }
}