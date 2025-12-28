package com.teste.angular.controller;

import com.teste.angular.models.Cliente;
import com.teste.angular.dto.ClienteDto;
import com.teste.angular.services.ClientesServices;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/v1/api/clientes")
public class ClientesController {

    @Autowired
    private ClientesServices clientesServices;

    @GetMapping("/listar")
    public ResponseEntity<List<ClienteDto>> lsitarClientes(){

        try {
            List<ClienteDto> clientes = clientesServices.listagemClientes();
            return ResponseEntity.ok(clientes);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }

    }

    @PostMapping("/salvar")
    public ResponseEntity<?> salvarClientes(@RequestBody @Valid ClienteDto clienteDto){

        try{

            Cliente clienteSalvo = clientesServices.salvarCliente(clienteDto);
            ClienteDto resposta = new ClienteDto(
                    clienteSalvo.getNome(),
                    clienteSalvo.getTelefone(),
                    clienteSalvo.getEmail(),
                    clienteSalvo.getNascimento()
            );

            return ResponseEntity.ok(resposta);

            } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erro ao salvar cliente: " + e.getMessage());

        }
    }
}
