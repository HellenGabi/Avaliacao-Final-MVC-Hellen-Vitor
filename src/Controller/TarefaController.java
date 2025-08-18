package Controller;

import Model.Tarefa;
import Patterns.Behavioral.TarefaObserver;
import Patterns.Creation.TarefaFactory;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TarefaController {
    private List<Tarefa> tarefas = new ArrayList<>();
    private TarefaObserver tarefaObserver = new TarefaObserver() {
        @Override
        public void notificar(Tarefa tarefa) {

        }
    };

    public void adicionarTarefa(String tipo, String titulo, String descricao, LocalDate prazo) {
        Tarefa tarefa = TarefaFactory.criarTarefa(tipo, titulo, descricao, prazo);
        tarefas.add(tarefa);
        tarefaObserver.notificar(tarefa);
    }

    public List<Tarefa> listarTarefas() {
        return tarefas;
    }

}
