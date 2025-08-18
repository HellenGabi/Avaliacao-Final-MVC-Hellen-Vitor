import Controller.TarefaController;
import Model.Tarefa;
import View.TarefaView;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
                TarefaController controller = new TarefaController();
                TarefaView view = new TarefaView();

                controller.adicionarTarefa("Normal",
                                          "Prova Ghost",
                                       "Prova muito dificil",
                                       LocalDate.of(2025,8,5));

//---------------------------------------------------------------------------------------------------------------

                controller.adicionarTarefa("Prioridade",
                                          "Estudar API",
                                       "Se não estudarmos, rodamos",
                                       LocalDate.of(2025, 8,19));


                for (Tarefa tarefa : controller.listarTarefas()) {
                    view.exibirTarefa(tarefa);
                }
            }
        }

