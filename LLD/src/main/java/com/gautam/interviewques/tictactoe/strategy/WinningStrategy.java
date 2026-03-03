package com.gautam.interviewques.tictactoe.strategy;

import com.gautam.interviewques.tictactoe.model.Board;
import com.gautam.interviewques.tictactoe.model.Player;

public interface WinningStrategy {

    boolean checkWinner(Board board , Player player);
}
