package com.gautam.interviewques.tictactoe.state;

import com.gautam.interviewques.tictactoe.Game;
import com.gautam.interviewques.tictactoe.model.Player;

public interface GameState {
    void handleMove(Game game, Player player, int row, int col);

}
