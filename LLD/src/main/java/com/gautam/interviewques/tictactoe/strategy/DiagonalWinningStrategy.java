package com.gautam.interviewques.tictactoe.strategy;

import com.gautam.interviewques.tictactoe.model.Board;
import com.gautam.interviewques.tictactoe.model.Player;

public class DiagonalWinningStrategy implements  WinningStrategy{
    @Override
    public boolean checkWinner(Board board, Player player) {

        // Main diagonal
        boolean mainDiagWin = true;
        for (int i = 0; i < board.getSize(); i++) {
            if (board.getCell(i, i).getSymbol() != player.getSymbol()) {
                mainDiagWin = false;
                break;
            }
        }
        if (mainDiagWin) return true;

        // Anti-diagonal
        boolean antiDiagWin = true;
        for (int i = 0; i < board.getSize(); i++) {
            if (board.getCell(i, board.getSize() - 1 - i).getSymbol() != player.getSymbol()) {
                antiDiagWin = false;
                break;
            }
        }
        return antiDiagWin;
    }
}
