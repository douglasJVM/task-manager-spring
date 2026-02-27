package com.dev.task_manager.controller;

import com.dev.task_manager.model.Tarefa;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class TarefaController {

    @GetMapping("/listar-tarefas")
    public List<Tarefa> listarTodas() {
        Tarefa t1 = new Tarefa(1L, "Estudar Spring Boot", true);
        Tarefa t2 = new Tarefa(2L, "Subir projeto no GitHub", false);
        Tarefa t3 = new Tarefa(3L, "Configurar o README", false);

        return Arrays.asList(t1, t2, t3);
    }
}