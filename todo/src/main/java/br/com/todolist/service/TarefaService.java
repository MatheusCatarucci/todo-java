package br.com.todolist.service;

import br.com.todolist.model.Tarefa;

import java.util.ArrayList;
import java.util.List;


public class TarefaService {
    private final List<Tarefa> tarefas = new ArrayList<>();

    public boolean adicionarTarefaService(Tarefa tarefa) {
        if (tarefa == null) return false;
        tarefas.add(tarefa);
        return true;
    }

    public List<Tarefa> listarTarefasService() {
        return List.copyOf(tarefas);
    }
}
