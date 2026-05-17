package LLDTicTacToe.Objects;


import LLDTicTacToe.Pair;

import java.util.ArrayList;
import java.util.List;


public class PlayingBoard {

    int size;

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public PlayingPiece[][] getBoard() {
        return board;
    }

    public void setBoard(PlayingPiece[][] board) {
        this.board = board;
    }

    PlayingPiece [][]board;

    public PlayingBoard(int size){
        this.size = size;
        this.board =  new PlayingPiece[size][size];
    }

    public boolean addPiece(int i, int j,PlayingPiece playingPiece){
        if(board[i][j] != null){
            return false;
        }
       board[i][j] = playingPiece;
        return true;
    }

    public List<Pair<Integer, Integer>> getFreeCells() {
        List<Pair<Integer, Integer>> freeCells = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] == null) {
                    Pair<Integer, Integer> rowColumn = new Pair<>(i, j);
                    freeCells.add(rowColumn);
                }
            }
        }

        return freeCells;
    }




    public void printPlayingBoard(){
        for(int i = 0 ; i < size ; i++){
            for(int j = 0 ; j < size ; j++){
                if (board[i][j] != null) {
                    System.out.print(board[i][j].playingPieceType.name() + "   ");
                } else {
                    System.out.print("    ");

                }
                System.out.print(" | ");
            }
            System.out.println();
        }
    }

}
