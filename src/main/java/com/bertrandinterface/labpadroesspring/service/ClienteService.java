package com.bertrandinterface.labpadroesspring.service;

import com.bertrandinterface.labpadroesspring.model.Cliente;

public interface ClienteService
{
    Iterable<Cliente> buscarTodos();

    Cliente buscarPorId(Long id);

    void inserir(Cliente cliente);

    void atualizar(Long id, Cliente cliente);

    void remover(Long id);
}
