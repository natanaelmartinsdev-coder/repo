package com.example.demo.controller.dto;

public record ViaCepResponse(
    String cep,
    String logradouro,
    String bairro,
    String localidade,
    String uf
) {}