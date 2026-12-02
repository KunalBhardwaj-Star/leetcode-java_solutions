class Solution {
    int u = -1 , v = -1;
    class DSU{
        int[] parent;
        int[] size;

        DSU(int n){
            this.parent = new int[n+1];
            this.size = new int[n+1];

            for(int i = 1 ; i <= n ; i++){
                parent[i] = i;
                size[i] = 1;
            }
        }

        int find(int x){
            if(parent[x] != x)
                parent[x] = find(parent[x]);

            return parent[x];
        }

        void union(int a , int b){
            int rootA = find(a);
            int rootB = find(b);

            if(rootA == rootB){
                u = a;
                v = b;
                return;
            }

            if(size[rootA] < size[rootB]){
                int temp = rootA;
                rootA = rootB;
                rootB = temp;
            }

            parent[rootB] = rootA;
            size[rootA] += size[rootB];
        }
    }
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;

        DSU dsu = new DSU(n);

        for(int[] e : edges){
            dsu.union(e[0] , e[1]);
        }

        return new int[] {u , v};
    }
}