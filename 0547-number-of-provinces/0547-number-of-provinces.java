class Solution {
    class DSU{
        int components;
        int[] par;
        int[] size;

        DSU(int n){
            this.components = n;
            this.par = new int[n];
            this.size = new int[n];

            for(int i = 0 ; i < n ; i++){
                par[i] = i;
                size[i] = 1;
            }
        }

        int find(int x){
            if(par[x] != x)
                par[x] = find(par[x]);

            return par[x];
        }

        void union(int x , int y){
            int rootX = find(x);
            int rootY = find(y);

            if(rootX == rootY)  return ;

            if(size[rootX] < size[rootY]){
                int temp = rootX;
                rootX = rootY;
                rootY = temp;
            }

            par[rootY] = rootX;
            size[rootX] += size[rootY];
            components--;
        }

        int countComp(){
            return components;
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

        return dsu.countComp();
    }
}