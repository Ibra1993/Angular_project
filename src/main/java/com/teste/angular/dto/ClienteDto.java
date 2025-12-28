package com.teste.angular.dto;

import com.teste.angular.models.Cliente;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ClienteDto {

    private String nome;
    private String telefone;
    private String email;
    private String nascimento;

    public ClienteDto(Cliente cliente){
        this.nome = cliente.getNome();
        this.telefone = cliente.getTelefone();
        this.email = cliente.getEmail();
        this.nascimento = cliente.getNascimento();

    }


}
