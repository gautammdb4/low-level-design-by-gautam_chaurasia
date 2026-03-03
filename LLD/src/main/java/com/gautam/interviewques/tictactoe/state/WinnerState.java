package com.gautam.interviewques.tictactoe.state;

import com.gautam.interviewques.tictactoe.Game;
import com.gautam.interviewques.tictactoe.exception.InvalidMoveException;
import com.gautam.interviewques.tictactoe.model.Player;

public class WinnerState implements  GameState{


    @Override
    public void handleMove(Game game, Player player, int row, int col) {
        throw new InvalidMoveException("Game is already over. " + game.getWinner().getName() + " has won.");
    }
}
