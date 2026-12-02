class Solution {
    private class DSU{
        int[] parent ;
        int[] size;
        int component;

        DSU(int n){
            this.parent = new int[n];
            this.size = new int[n];
            this.component = n;

            for(int i = 0 ; i < n ;  i++){
                parent[i] = i;
                size[i] = 1;
            }
        }

        private int find(int x){
            if(parent[x] != x){
                parent[x] = find(parent[x]);
            }

            return parent[x];
        }

        private void union(int a , int b){
            int rootA = find(a);
            int rootB = find(b);

            if(rootA == rootB)  return ;

            if(size[rootA] < size[rootB]){
                int temp = rootB;
                rootB = rootA;
                rootA = temp;
            }

            parent[rootB] = rootA;
            size[rootA] += size[rootB];
            component--;
        }

        private int getComponent(){
            return component;
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;

        DSU dsu = new DSU(n);

        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < n ; j++){
                if(isConnected[i][j] == 1)
                    dsu.union(i , j);
            }
        }

        return dsu.getComponent();
    }
}