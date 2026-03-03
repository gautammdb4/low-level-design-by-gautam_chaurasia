package com.gautam.interviewques.tictactoe.observer;

import com.gautam.interviewques.tictactoe.Game;

import java.util.ArrayList;
import java.util.List;

public abstract class GameSubject {

    List<GameObserver> observers = new ArrayList<>() ;

    public  void  addObserver(GameObserver  gameObserver)
    {
        observers.add(gameObserver);
    }

    public  void  removeObserver(GameObserver  gameObserver)
    {
        observers.remove(gameObserver);
    }

    public  void  notifyObservers()
    {
        for(GameObserver observer :observers)
            observer.update((Game) this);
    }
}
