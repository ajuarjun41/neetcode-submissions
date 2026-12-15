class Solution {
    public int numIslands(char[][] grid) {

        int count=0;

        int row = grid.length;
        int col = grid[0].length;

        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){

                if(grid[i][j]=='1'){
                    count++;
                    bfs(i,j,grid);
                }
            }
        }

        return count;
        
    }

    public void bfs (int row ,int col,char[][] grid){
          int [][] directions ={{0,1},{1,0},{-1,0},{0,-1}};
          Queue<int[]> queue = new ArrayDeque<>();
          queue.offer(new int[]{row,col});
          grid[row][col] = '0';

          while(!queue.isEmpty()){

            int[] rc =queue.poll();

          for(int [] dir:directions){
            int nr= rc[0]+dir[0];
            int nc= rc[1]+dir[1];

            if(nr>=0 && nc>=0 && nr<grid.length && nc <grid[0].length){
                if(grid[nr][nc]=='1'){
                    queue.offer(new int[]{nr,nc});
                    grid[nr][nc] ='0';
                }
            }
          }

          }



    }
}
