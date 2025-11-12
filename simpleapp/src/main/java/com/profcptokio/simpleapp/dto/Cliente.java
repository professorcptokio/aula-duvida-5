package com.profcptokio.simpleapp.dto;

import lombok.Data;

@Data
public class Cliente {
    
    private int id;
    private String nome;
    private String nif;
    private int idade;
    private String morada;
}
