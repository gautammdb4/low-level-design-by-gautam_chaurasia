package com.gautam.interviewques.tictactoe.exception;

public class InvalidMoveException extends  RuntimeException{

    public InvalidMoveException(String message)
    {
        super(message);
    }

}
