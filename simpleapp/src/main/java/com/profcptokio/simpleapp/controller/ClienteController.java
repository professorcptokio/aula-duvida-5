package com.profcptokio.simpleapp.controller;

import org.springframework.web.bind.annotation.RestController;

import com.profcptokio.simpleapp.dto.Cliente;

import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class ClienteController {
    
    @GetMapping("/")
    public Cliente gCliente() {
        Cliente cliente =  new Cliente();
        cliente.setId(1);
        cliente.setNome("Test Cliente");

        return cliente;

    }
    

}
