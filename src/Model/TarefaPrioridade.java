package Model;

import java.time.LocalDate;

public class TarefaPrioridade extends Tarefa {
    public TarefaPrioridade (String tipo, String titulo, String descricao, LocalDate prazo){
        super(tipo, titulo, descricao, prazo);
    }

    @Override
    public String getTipo(){
        return "Prioridade";
    }
}
