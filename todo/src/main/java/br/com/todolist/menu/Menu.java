package br.com.todolist.menu;


import br.com.todolist.model.Tarefa;
import br.com.todolist.service.TarefaService;

import java.util.List;
import java.util.Scanner;

public class Menu {
    private final Scanner scanner = new Scanner(System.in);
    private final TarefaService tarefaService = new TarefaService();

    public void exibir() {
        int opcao;
        System.out.println("1 - Adicionar tarefas");
        System.out.println("2 - Listar tarefas");
        System.out.println("3 - Concluir tarefas");
        System.out.println("4 - Remover tarefas");
        System.out.println("0 - Sair");
        System.out.print("\nEscolha uma opção: ");
        opcao = scanner.nextInt();
        scanner.nextLine();
        switch (opcao) {
            case 1:
                adicionarTarefa();
                break;

            case 2:
                listarTarefas();
                break;

            case 3:
                System.out.println("Concluir tarefa selecionado!");
                break;

            case 4:
                System.out.println("Remover tarefa selecionado!");
                break;

            case 0:
                System.out.println("Encerrando aplicação...");
                break;

            default:
                System.out.println("Opção inválida!");
                break;
        }
    }

    public void adicionarTarefa() {
        limparTerminal();
        System.out.println("Nome da tarefa: ");
        String nome = scanner.nextLine().trim();

        Tarefa tarefa = new Tarefa(nome, false);
        boolean adicionada = tarefaService.adicionarTarefaService(tarefa);

        if (adicionada) {
            System.out.println("Tarefa " + nome + " adicionada com sucesso!");
        } else {
            System.out.println("Não foi possível adicionar a tarefa.");
        }
    }

    public void listarTarefas() {
        List<Tarefa> tarefas = tarefaService.listarTarefasService();
        for (Tarefa tarefa : tarefas) {
            System.out.println(tarefa.getNomeTarefa());
        }
    }

    public static void limparTerminal() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}