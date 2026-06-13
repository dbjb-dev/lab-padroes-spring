package com.bertrandinterface.labpadroesspring.service.impl;

import com.bertrandinterface.labpadroesspring.model.Cliente;
import com.bertrandinterface.labpadroesspring.model.ClienteRepository;
import com.bertrandinterface.labpadroesspring.model.Endereco;
import com.bertrandinterface.labpadroesspring.model.EnderecoRepository;
import com.bertrandinterface.labpadroesspring.service.ClienteService;
import com.bertrandinterface.labpadroesspring.service.ViaCepService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ClienteServiceImpl implements ClienteService
{
    @Autowired
    ClienteRepository clienteRepository;

    @Autowired
    EnderecoRepository enderecoRepository;

    @Autowired
    private ViaCepService viaCepService;

    @Override
    public Iterable<Cliente> buscarTodos()
    {
        return clienteRepository.findAll();
    }

    @Override
    public Cliente buscarPorId(Long id)
    {
        return clienteRepository.findById(id).orElse(null);
    }

    @Override
    public void inserir(Cliente cliente)
    {
        salvarClienteComCep(cliente);
    }

    @Override
    public void atualizar(Long id, Cliente cliente)
    {
        Optional<Cliente> clienteBd = clienteRepository.findById(id);
        if (clienteBd.isEmpty()) return;
        salvarClienteComCep(cliente);
    }

    private void salvarClienteComCep(Cliente cliente)
    {
        String cep = cliente.getEndereco().getCep();
        Endereco endereco = enderecoRepository.findById(cep).orElseGet(() -> {
            Endereco novoEndereco = viaCepService.consultarCep(cep);
            enderecoRepository.save(novoEndereco);
            return novoEndereco;
        });
        cliente.setEndereco(endereco);
        clienteRepository.save(cliente);
    }

    @Override
    public void remover(Long id)
    {
        clienteRepository.deleteById(id);
    }
}
