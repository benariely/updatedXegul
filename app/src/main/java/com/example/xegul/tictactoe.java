package com.example.xegul;


public class tictactoe {
        private int[][] board;
        private int numTurns;
        private int currentPlayer; // 1 for Player 1 (X), -1 for Player 2 (O)
        private boolean gameOver;



        public tictactoe()
        {
            board= new int[3][3];
            numTurns=0;
            currentPlayer=1;
            gameOver=false;
        }
        public boolean isAvailable(int row, int col)
        {
            return board[row][col] ==0;
        }
        // make the move - assume the move is valid!
        // meaning available(row,col) is true
        public void makeMove(int row,int col)
        {
            board[row][col]=currentPlayer;
            numTurns++;
            changePlayer();

        }
        public void changePlayer()
        {
            currentPlayer*=-1;
        }
        public int GetPlayer(){
            return currentPlayer;
        }
        public boolean checkWin()
        {
            for(int i=0; i<3; i++)
            {
                int sumRow=0;
                int sumCol = 0;

                for(int j=0; j<3; j++){
                    sumRow+= board[i][j];
                    sumCol +=board[j][i];
                }
                // finished row
                if(sumRow==3 || sumRow==-3 || sumCol==3 || sumCol==-3) {
                    gameOver = true;
                    return true;
                }

            }

            if(board[0][0] + board[1][1] + board[2][2] == 3
                    || board[0][0] + board[1][1] + board[2][2] == -3
                    ||board[0][2] + board[1][1] + board[2][0] == 3
                    || board[0][2] + board[1][1] + board[2][0] == -3){
                gameOver=true;
                return true;
            }

            return false;
        }
        public boolean isTie()
        {
            return numTurns==9;
        }

        public int getCurrentPlayer() {
            return currentPlayer;
        }
        public void reset(){

            board= new int[3][3];
            numTurns=0;
            currentPlayer=1;
            gameOver=false;
        }


    }

