package View;

import Model.Tarefa;
import Patterns.Behavioral.TarefaObs;

public class  TarefaView extends TarefaObs {
    public void exibirTarefa(Tarefa tarefa) {
        System.out.println("-------------------------------------------------------------------");
        System.out.println("Status: " + tarefa.getTipo());
        System.out.println("Tarefa: " + tarefa.getTitulo());
        System.out.println("Descrição: " + tarefa.getDescricao());
        System.out.println("Prazo: " + tarefa.getPrazo());
        System.out.println("-------------------------------------------------------------------");


    }
    @Override
    public void notificar(Tarefa tarefa){
        exibirTarefa(tarefa);
    }

}
