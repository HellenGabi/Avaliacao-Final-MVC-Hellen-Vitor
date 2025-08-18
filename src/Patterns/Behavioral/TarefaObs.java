package Patterns.Behavioral;

import Model.Tarefa;

import java.util.ArrayList;
import java.util.List;

public abstract class  TarefaObs{
    private List<TarefaObserver> observer = new ArrayList<>();

    public void addObserver (TarefaObserver observers){
        observer.add(observers);
    }
    public void NotificarObserver(Tarefa tarefa){
        observer.forEach(observer -> observer.notificar(tarefa));
    }

    public abstract void notificar(Tarefa tarefa);
}
