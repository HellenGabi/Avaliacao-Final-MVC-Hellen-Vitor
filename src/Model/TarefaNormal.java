package Model;

import java.time.LocalDate;

public class TarefaNormal extends Tarefa {
    public TarefaNormal(String titulo, String descricao, LocalDate prazo){
        super(titulo, descricao, prazo);
    }
    @Override
    public String getStatus(){
        return "Normal";
    }
}
