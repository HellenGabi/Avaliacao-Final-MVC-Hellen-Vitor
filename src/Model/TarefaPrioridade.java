package Model;

import java.time.LocalDate;

public class TarefaPrioridade extends Tarefa {
    public TarefaPrioridade (String titulo, String descricao, LocalDate prazo){
        super(titulo, descricao, prazo);
    }

    @Override
    public String getStatus(){
        return "Prioridade";
    }
}
