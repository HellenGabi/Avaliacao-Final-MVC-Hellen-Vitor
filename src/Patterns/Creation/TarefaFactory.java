package Patterns.Creation;

import Model.Tarefa;
import Model.TarefaNormal;
import Model.TarefaPrioridade;

import java.time.LocalDate;

public class TarefaFactory {
    public static Tarefa criarTarefa(String tipo, String titulo, String descricao, LocalDate prazo){
        if (tipo.equals("Prioridadr")){
            return new TarefaPrioridade(titulo, descricao, prazo);
        }else{
            return new TarefaNormal(titulo,descricao,prazo);
        }
    }
}
