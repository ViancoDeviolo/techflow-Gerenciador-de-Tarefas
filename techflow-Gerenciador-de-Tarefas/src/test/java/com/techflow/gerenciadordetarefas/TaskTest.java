package com.techflow.gerenciadordetarefas;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class TaskTest {

    @Test
    public void testCriacaoTarefa() {
        Task t = new Task(1, "Teste", "Descrição");
        assertEquals("Teste", t.getTitle());
        assertFalse(t.isCompleted());
    }
}
