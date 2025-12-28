package com.teste.angular.services;

import com.teste.angular.models.Cliente;
import com.teste.angular.dto.ClienteDto;
import com.teste.angular.repositories.ClienteRepository;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ClientesServices {

    @Autowired
    private  ClienteRepository clienteRepository;
    private final Validator validator;

    public ClientesServices(Validator validator) {
        this.validator = validator;
    }

    public List<ClienteDto> listagemClientes(){
        List<Cliente> clientes = clienteRepository.findAll();
        return clientes.stream().map(ClienteDto::new).collect(Collectors.toList());
    }


    public Cliente salvarCliente(ClienteDto dto) {
        Cliente cliente = new Cliente();
        cliente.setNome(dto.getNome());
        cliente.setTelefone(dto.getTelefone());
        cliente.setEmail(dto.getEmail());
        cliente.setNascimento(dto.getNascimento());

        Set<ConstraintViolation<Cliente>> violations = validator.validate(cliente);
        if (!violations.isEmpty()) {
            Map<String, String> errors = new HashMap<>();
            for (ConstraintViolation<Cliente> v : violations) {
                errors.put(v.getPropertyPath().toString(), v.getMessage());
            }
            throw new ConstraintViolationException(violations);
        }

        return clienteRepository.save(cliente);
    }


}

