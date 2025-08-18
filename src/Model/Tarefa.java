package Model;

import java.time.LocalDate;

public abstract class Tarefa {

    private String tipo;
    private String titulo;
    private String descricao;
    private LocalDate prazo;


    public Tarefa(String tipo, String titulo, String descricao, LocalDate prazo) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.prazo = prazo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public LocalDate getPrazo() {
        return prazo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}

