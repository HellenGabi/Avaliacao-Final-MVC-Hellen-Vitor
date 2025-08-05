package Patterns.Behavioral;

import Model.Tarefa;

import java.util.ArrayList;
import java.util.List;

public interface TarefaObserver {
    void notificar(Tarefa tarefa);
}
