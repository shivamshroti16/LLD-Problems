package LLDTicTacToe;

import LLDTicTacToe.Objects.*;

import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;


public class TicTacToeGame {

    Deque<Player> players;
    PlayingBoard playingBoard;

    public void initializeGame(){
        players = new LinkedList<>();
        XPlayingPiece crossPiece = new XPlayingPiece();
        Player player1 = new Player("Player1", crossPiece);

        OPlayingPiece noughtsPiece = new OPlayingPiece();
        Player player2 = new Player("Player2", noughtsPiece);

        players.add(player1);
        players.add(player2);

        //initializeBoard
        playingBoard = new PlayingBoard(3);
    }

    public String startGame(){
        boolean isWinner = true;
        while(isWinner){
            Player playerTurn = players.removeFirst();
            playingBoard.printPlayingBoard();
            List<Pair<Integer, Integer>> freeSpaces =  playingBoard.getFreeCells();
            if(freeSpaces.isEmpty()) {
                isWinner = false;
                continue;
            }

            System.out.print("Player:" + playerTurn.getName() + " Enter row,column: ");
            Scanner inputScanner = new Scanner(System.in);
            String s = inputScanner.nextLine();
            String[] values = s.split(",");
            int inputRow = Integer.valueOf(values[0]);
            int inputColumn = Integer.valueOf(values[1]);

            boolean pieceAddedSuccessfully = playingBoard.addPiece(inputRow,inputColumn, playerTurn.getPlayingPiece());
            if(!pieceAddedSuccessfully) {
                //player can not insert the piece into this cell, player has to choose another cell
                System.out.println("Incorredt possition chosen, try again");
                players.addFirst(playerTurn);
                continue;
            }
            players.addLast(playerTurn);

            boolean winner = isThereWinner(inputRow, inputColumn, playerTurn.getPlayingPiece().playingPieceType);
            if(winner) {
                playingBoard.printPlayingBoard();
                return playerTurn.getName();
            }


        }
        return "tie";
    }

    public boolean isThereWinner(int row, int column, PlayingPieceType pieceType) {

        boolean rowMatch = true;
        boolean columnMatch = true;
        boolean diagonalMatch = true;
        boolean antiDiagonalMatch = true;

        //need to check in row
        for(int i=0;i<playingBoard.getSize();i++) {

            if(playingBoard.getBoard()[row][i] == null || playingBoard.getBoard()[row][i].playingPieceType != pieceType) {
                rowMatch = false;
            }
        }

        //need to check in column
        for(int i=0;i<playingBoard.getSize();i++) {

            if(playingBoard.getBoard()[i][column] == null || playingBoard.getBoard()[i][column].playingPieceType != pieceType) {
                columnMatch = false;
            }
        }

        //need to check diagonals
        for(int i=0, j=0; i<playingBoard.getSize();i++,j++) {
            if (playingBoard.getBoard()[i][j] == null || playingBoard.getBoard()[i][j].playingPieceType != pieceType) {
                diagonalMatch = false;
            }
        }

        //need to check anti-diagonals
        for(int i=0, j=playingBoard.getSize()-1; i<playingBoard.getSize();i++,j--) {
            if (playingBoard.getBoard()[i][j] == null || playingBoard.getBoard()[i][j].playingPieceType != pieceType) {
                antiDiagonalMatch = false;
            }
        }

        return rowMatch || columnMatch || diagonalMatch || antiDiagonalMatch;
    }



}
