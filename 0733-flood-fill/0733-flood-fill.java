class Solution {
    void dfs(int i, int j, int[][] image, int newColor,int orgColor){
        int n = image.length;
        int m = image[0].length;

        if(i<0 || j<0 || i>=n || j>=m || image[i][j] != orgColor || image[i][j] == newColor){
            return;
        }
        image[i][j] = newColor;
        dfs(i-1,j,image,newColor, orgColor);//top
        dfs(i,j+1,image,newColor, orgColor);//right
        dfs(i+1,j,image,newColor, orgColor);//bottom
        dfs(i,j-1,image,newColor, orgColor);//left


    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int n = image.length;
        int m = image[0].length;

        dfs(sr,sc,image,color,image[sr][sc]);

        return image;
        //image[sr][sc] = original clr
        //color = new Color

    }
}