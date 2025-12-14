package com.example.demo.service;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import com.example.demo.entity.Tarefa;

@SpringBootTest
@ExtendWith(SpringExtension.class)
@TestMethodOrder(OrderAnnotation.class)
class TarefaTest {

    @Autowired
    private TarefaServiceImpl ts;

    // Armazena o ID da tarefa criada
    private static Long idSalvo;

    @Test
    @Order(1)
    public void insere() {
        Tarefa tarefa = new Tarefa();
        tarefa.setNome("Pedro Santos - RU 1234567");
        tarefa.setDataEntrega(LocalDate.of(2024, 6, 20));
        tarefa.setResponsavel("Pedro Henrique Santos Pereira De Sousa");

        ts.salvar(tarefa);

        assertNotNull(tarefa.getId(), "ID não foi gerado.");
        idSalvo = tarefa.getId();
    }

    @Test
    @Order(2)
    public void pesquisaPeloId() {
        Tarefa tarefa = ts.buscarPorId(idSalvo);

        assertNotNull(tarefa, "Tarefa não encontrada!");
        System.out.println("Pesquisada: " + tarefa);
    }

    @Test
    @Order(3)
    public void atualiza() {
        Tarefa tarefa = ts.buscarPorId(idSalvo);
        tarefa.setNome("Pedro Santos - RU 1234567 (Atualizado)");

        ts.editar(tarefa);

        Tarefa atualizada = ts.buscarPorId(idSalvo);
        assertEquals("Pedro Santos - RU 1234567 (Atualizado)",
                atualizada.getNome(),
                "Nome não foi atualizado corretamente!");
    }

    @Test
    @Order(4)
    public void remove() {
        Tarefa tarefa = ts.buscarPorId(idSalvo);
        ts.excluir(tarefa.getId());

        Tarefa removida = ts.buscarPorId(idSalvo);
        assertNull(removida, "A tarefa deveria ter sido removida!");
    }
}
