package br.com.todolist.model;

public class Tarefa {
    private String nome;
    private boolean status;

    public Tarefa(String nome, boolean status) {
        this.nome = nome;
        // status representa se a tarefa já foi concluída
        // true -> Já foi concluída
        // false -> Não foi conluída
        this.status = status;
    }

    public String getNomeTarefa() {
        return nome;
    }

    public boolean getStatusTarefa() {
        return status;
    }

    public void finalizardTarefa() {
        this.status = true;
    }

    public void iniciarTarefa() {
        this.status = false;
    }
}
