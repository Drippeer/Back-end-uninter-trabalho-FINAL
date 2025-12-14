package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dao.TarefaDao;
import com.example.demo.entity.Tarefa;

@Service
@Transactional(readOnly = false)
public class TarefaServiceImpl implements TarefaService {

    @Autowired
    private TarefaDao dao;

    @Override
    public void salvar(Tarefa tarefa) {
        dao.save(tarefa);
    }

    @Override
    public void editar(Tarefa tarefa) {
        dao.update(tarefa);
    }

    @Override
    public void excluir(Long id) {
        dao.delete(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Tarefa buscarPorId(Long id) {
        return dao.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Tarefa> buscaTodos() {
        return dao.findAll();
    }
}
