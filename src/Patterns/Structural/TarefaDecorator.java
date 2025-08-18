package Patterns.Structural;

import Model.Tarefa;

public abstract class TarefaDecorator extends Tarefa {
    protected Tarefa tarefaDecorada;

    public TarefaDecorator(Tarefa tarefa) {
        super(tarefa.getTipo(), tarefa.getTitulo(), tarefa.getDescricao(), tarefa.getPrazo());
        this.tarefaDecorada = tarefa;
    }

    public abstract String getTipo();
}
