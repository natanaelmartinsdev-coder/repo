package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.demo.controller.dto.ViaCepResponse;
import com.example.demo.service.ApplicationService;

@RestController
@RequestMapping("/registros")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @GetMapping("/{cep}")
    public ViaCepResponse getString(@PathVariable String cep) {
        RestTemplate restTemplate = new RestTemplate();

        ViaCepResponse response = restTemplate.getForObject("https://viacep.com.br/ws/" + cep + "/json/",
                ViaCepResponse.class);

        return response;
    }

    @PostMapping
    public ResponseEntity<String> postString() {
        return ResponseEntity.status(HttpStatus.CREATED).body(applicationService.criarRegistro());
    }
}