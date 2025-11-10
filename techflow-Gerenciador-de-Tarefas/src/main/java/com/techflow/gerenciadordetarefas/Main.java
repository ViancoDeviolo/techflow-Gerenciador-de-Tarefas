package com.techflow.gerenciadordetarefas;

public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();

        manager.addTask(new Task(1, "Configurar GitHub Actions", "Automatizar testes"));
        manager.addTask(new Task(2, "Criar README.md", "Adicionar objetivo e escopo"));
        manager.addTask(new Task(3, "Implementar CRUD", "Criar operações básicas"));

        System.out.println("=== Lista de Tarefas ===");
        for (Task t : manager.getTasks()) {
            System.out.println(t);
        }

        manager.updateTask(1, "Configurar CI", "Pipeline de testes", true);
        System.out.println("\nApós atualização:");
        for (Task t : manager.getTasks()) {
            System.out.println(t);
        }
    }
}
