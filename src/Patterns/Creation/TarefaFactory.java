package Patterns.Creation;

import Model.Tarefa;
import Model.TarefaNormal;
import Model.TarefaPrioridade;

import java.time.LocalDate;

public class TarefaFactory {
    public static Tarefa criarTarefa(String tipo, String titulo, String descricao, LocalDate prazo){
        if (tipo.equals("Prioridade")){
            return new TarefaPrioridade(tipo, titulo, descricao,prazo );
        }else{
            return new TarefaNormal(tipo, titulo,descricao,prazo );
        }
    }
}
