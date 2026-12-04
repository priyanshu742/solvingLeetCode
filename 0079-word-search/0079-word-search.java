class Solution 
{
    public boolean exist(char[][] board, String word) 
    {
        int row=board.length;
        int column=board[0].length;
        int []rowMov={+1,0,0,-1};
        int []colMov={0,-1,+1,0};
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<column;j++)
            {
                // if the first letters is matching then start the search
                if(board[i][j]==word.charAt(0) && check(board,word,i,j,row,column,0,rowMov,colMov))
                {
                    return true;
                }
            }
        }
        return false;
    }
    public boolean check(char[][]board,String word,int i,int j,int row,int column,int index,int []rowMov,int [] colMov)
    {
        // if the word string is exhausted
        if(index==word.length())
        {
            return true;
        }
        // if the index is valid,unvisited and correct
        if(i<0 || j<0 || i>=row || j>=column|| board[i][j]=='$' || board[i][j]!=word.charAt(index))
        {
            return false;
        }
        char temp=board[i][j]; // actual value
        board[i][j]='$'; // visited
        // exploring all 4 directions
        for(int ind=0;ind<4;ind++)
        {
            int nextRow=i+rowMov[ind];
            int nextCol=j+colMov[ind];
            if(check(board,word,nextRow,nextCol,row,column,index+1,rowMov,colMov))
            {
                return true;
            }
        }
        board[i][j]=temp; // unvisited
        return false; // if no adjacent index has the required value
    }
}