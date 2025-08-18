package Model;

import java.time.LocalDate;

public class TarefaNormal extends Tarefa {
    public TarefaNormal(String tipo, String titulo, String descricao, LocalDate prazo){
        super(tipo,titulo, descricao,prazo );
    }

    @Override
    public String getTipo(){
        return "Normal";
    }
}
