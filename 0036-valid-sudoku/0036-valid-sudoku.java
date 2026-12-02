class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i=0;i<9;i++){
            HashSet<Character> st=new HashSet<>();
               for(int j=0;j<9;j++){
                if(board[i][j]=='.') continue;
               if(st.contains(board[i][j])){
                return false;
               }
                st.add(board[i][j]);
            }
        }
        for(int i=0;i<9;i++){
             HashSet<Character> colt=new HashSet<>();
              for(int j=0;j<9;j++){
               if(board[j][i]=='.') continue;
               if(colt.contains(board[j][i])){
                 return false;
               }
                colt.add(board[j][i]);
            }
        }
        for(int rows=0;rows<3;rows++){
            for(int cols=0;cols<3;cols++){
                HashSet<Character> ss=new HashSet<>();
              for(int i=0;i<3;i++){
                for(int j=0;j<3;j++){
                if(board[3*rows+i][3*cols+j]=='.') continue;
                if(ss.contains(board[3*rows+i][3*cols+j])){
                    return false;
                }
                ss.add(board[3*rows+i][3*cols+j]);
              }
            }
           }
        }
        return true;
    }
}