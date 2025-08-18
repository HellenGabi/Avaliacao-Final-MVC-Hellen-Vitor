README 

Hellen Gabriela Scarantti / Vitor Eduardo Eleoterio

📓Qual arquitetura foi escolhida (MVC, MVP ou MVVM)?
A arquitetura MVC foi a escolhida por conta que já estamos acostumados a usar essa arquitetura. O MVC ajuda muito por conta que separa as partes do projeto, porque cada parte cuida de uma responsabilidade corretamente.

📂Quais padrões foram aplicados?(explicar onde e por quê)
Na criação foi usado o padrão Factory Method para fazer as classes, por conta que as subclasses vão ser direcionadas para onde vão instanciar. Já na parte estrutural escolhemos o padrão Decorator por conta que não irá mudar a estrutura principal, o nosso, por exemplo é o Tarefa onde vai ser a base e as outras camadas seriam a TarefaNormal e TarefaPrioridade, que mudam conforme a prioridade. E na parte comportamental optamos por escolher o padrão Observer já que o Objeto(notificar), onde vai notificar automaticamente os outros objetos quando houver mudança.

⚙️Como rodar o sistema e exemplos de uso via  main()
Na main,declaramos a nossa classe TarefaController e TarefaView e adicionamos um objeto em cada em seguida atribuímos uma tarefa, onde devemos adicionar tipo, título, descrição e o prazo, logo em baixo criamos um for para listar todas as tarefas que já foram atribuídas.

EX:

controller.adicionarTarefa("Prioridade", "Estudar API", "Se não estudarmos, rodamos", LocalDate.of(2025, 8,19));
