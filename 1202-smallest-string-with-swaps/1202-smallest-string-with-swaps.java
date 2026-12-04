class Solution {
    int[] parent;
    int[] size;

    int find(int x){
        if(parent[x] != x)
            parent[x] = find(parent[x]);

        return parent[x];
    }

    void union(int x , int y){
        int rootX = find(x);
        int rootY = find(y);

        if(rootX == rootY) return;

        if(size[rootX] < size[rootY]){
            int temp = rootX;
            rootX = rootY;
            rootY = temp;
        }

        parent[rootY] = rootX;
        size[rootX] += size[rootY];
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        parent = new int[n];
        size = new int[n];

        for(int i = 0 ; i < n ; i++){
            parent[i] = i;
            size[i] = 1;
        }

        for(List<Integer> pair : pairs){
            union(pair.get(0) , pair.get(1));
        }

        HashMap<Integer , List<Integer>> map = new HashMap<>();

        for(int i = 0; i < n ; i++){
            int get = find(i);

            map.computeIfAbsent(get , k -> new ArrayList<>()).add(i);
        }

        char[] ans = s.toCharArray();

        for(List<Integer>indices : map.values()){
            List<Character> Char = new ArrayList<>();

            for(int i : indices){
                Char.add(s.charAt(i));
            }

            Collections.sort(indices);
            Collections.sort(Char);

            for(int i = 0 ; i < indices.size() ; i++){
                ans[indices.get(i)] = Char.get(i);
            }
        }

        return new String(ans);
    }
}