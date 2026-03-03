package com.gautam.interviewques.tictactoe.model;

import com.gautam.interviewques.tictactoe.enums.Symbol;
import com.gautam.interviewques.tictactoe.exception.InvalidMoveException;

public class Board {

    private final Cell [][] board ;
    private int size ;
    private int movesCount;

    public Board(int size) {
        this.size= size ;
        this.board = new Cell[size][size];
        this.movesCount = 0;

        initializeBoard();
    }

    private void initializeBoard()
    {
        for (int row=0 ; row< size ; row++)
        {
            for(int col =0 ; col <size ; col++)
                board[row][col]= new Cell();
        }
    }

    public boolean placeSymbol(int row , int col , Symbol symbol)
    {
        if(row < 0 || row >=size || col <0 || col>=size )
            throw new InvalidMoveException("Invalid Position: out of Bound ");

        if(board[row][col].getSymbol() != Symbol.EMPTY)
              throw  new InvalidMoveException("Invalid Position: Cell is already Occupied");

        board[row][col].setSymbol(symbol);
        movesCount++;
        return true;

    }

    public Cell getCell(int row, int col) {
        if (row < 0 || row >= size || col < 0 || col >= size) {
            return null;
        }
        return board[row][col];
    }


    public boolean isEmptyCell(int row , int col)
    {
        return board[row][col].getSymbol()==Symbol.EMPTY;
    }

    public boolean isFull() {
        return movesCount == size * size;
    }


    public void printBoard(){

        System.out.println("----------");

        for(int i=0 ; i<size;i++) {
            System.out.print("| ");
            for(int j=0 ; j<size;j++)
            {
                Symbol symbol =board[i][j].getSymbol();
                System.out.print(symbol.getChar()+" | ");
            }
            System.out.println("\n-------------");
            }
        }

    public int getSize() {
        return size;
    }

}
