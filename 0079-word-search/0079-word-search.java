class Solution 
{
    public boolean exist(char[][] board, String word) 
    {
        int row=board.length;
        int column=board[0].length;
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<column;j++)
            {
                if(board[i][j]==word.charAt(0) && check(board,word,row,column,i,j,0))
                {
                    return true;
                }
            }
        }
        return false;
    }
    public boolean check(char[][] board,String word,int row,int column,int i,int j,int index) 
    {
        if(index==word.length())
        {
            return true;
        }
        if(i<0 || j<0 || i>=row || j>=column || board[i][j]=='$')
        {
            return false;
        }
        if(board[i][j]!=word.charAt(index))
        {
            return false;
        }
        char temp=board[i][j]; // actual value
        board[i][j]='$'; // visited
        // searching in all possible directions and storing true if found in any one direction
        boolean result=check(board,word,row,column,i+1,j,index+1) || check(board,word,row,column,i-1,j,index+1) || check(board,word,row,column,i,j+1,index+1) || check(board,word,row,column,i,j-1,index+1);
        board[i][j]=temp; // unvisited
        return result;
    }
}