package Patterns.Structural;

import Model.Tarefa;

public class TarefaConcluidaD extends TarefaDecorator{
    public TarefaConcluidaD(Tarefa tarefa) {
        super(tarefa);
    }

    @Override
    public String getTipo() {
        return tarefaDecorada.getTipo() + " - Concluída";
    }
}

