class Solution {
    int[] parent;
    int[] size;

    int find(int x){
        if(parent[x] != x){
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    void union(int a , int b){
        int rootA = find(a);
        int rootB = find(b);

        if(rootA == rootB) return ;

        if(size[rootA] < size[rootB]){
            int temp = rootA;
            rootA = rootB;
            rootB = temp;
        }

        parent[rootB] = rootA;
        size[rootA] += size[rootB];
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        size = new int[n];

        for(int i = 0 ; i < n ; i++){
            parent[i] = i;
            size[i] = 1;
        }

        for(List<Integer> curr : pairs){
            union(curr.get(0) , curr.get(1));
        }

        HashMap<Integer , List<Integer>> map = new HashMap<>();

        for(int i = 0 ; i < n ; i++){
            int root = find(i);

            map.computeIfAbsent(root , k -> new ArrayList<>()).add(i);
        }

        char ans[] = s.toCharArray();

        for (List<Integer> indices : map.values()) {

            List<Character> chars = new ArrayList<>();

            for (int idx : indices) {
                chars.add(s.charAt(idx));
            }

            Collections.sort(indices);
            Collections.sort(chars);

            for (int i = 0; i < indices.size(); i++) {
                ans[indices.get(i)] = chars.get(i);
            }
        }

        return new String(ans);
    }
}