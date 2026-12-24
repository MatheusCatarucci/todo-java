package br.com.todolist;

import br.com.todolist.menu.Menu;

public class Main {

    public static void main(String[] args) {
        System.out.println("===== TODO LIST =====");
        System.out.println("Aplicação iniciada!");
        System.out.println("");
        Menu menu_object = new Menu();

        while (true) {
            menu_object.exibir();
        }
    }
}