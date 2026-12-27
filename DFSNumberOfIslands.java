class DFSNumberOfIslands
{
    public static void dfs(int r,int c,char[][] grid)
    {
        int rows = grid.length;
        int cols = grid[0].length;

        if(r<0||c<0||r>=rows||r>=cols||grid[r][c]=='0')
        {
            return ;
        }
        grid[r][c]='0';

        dfs(r+1,c,grid);
        dfs(r-1,c,grid);
        dfs(r,c+1,grid);
        dfs(r,c-1,grid);
    }

    public int numIslands(char[][] grid)
    {
        int rows = grid.length;
        int cols = grid[0].length;

        int r=0,c=0;
        int count = 0;

        for(r=0;r<rows;r++)
        {
            for(c=0;c<cols;c++)
            {
                if(grid[r][c]=='1')
                {
                    count++;
                    dfs(r,c,grid);
                }
            }
        }
        return count;
    }

   public static void main(String[] args) {
       char[][] grid = {
           {'1','1','0','0','0'},
           {'1','1','0','0','0'},
           {'0','0','1','0','0'},
           {'0','0','0','1','1'}
       };
       DFSNumberOfIslands s = new DFSNumberOfIslands();
       int result = s.numIslands(grid);
       System.out.println(result);
   }
}