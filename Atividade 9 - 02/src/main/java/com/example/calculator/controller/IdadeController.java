package com.example.calculator.controller;

import com.example.calculator.dto.PessoaRequest;
import com.example.calculator.dto.IdadeResponse;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.time.Period;

@RestController
@RequestMapping("/api")
public class IdadeController {

    @PostMapping("/calcular-idade")
    public IdadeResponse calcularIdade(@RequestBody PessoaRequest request) {
        LocalDate hoje = LocalDate.now();
        Period periodo = Period.between(request.getDataNascimento(), hoje);
        
        String nomeCompleto = request.getNome();
        if (request.getSobrenome() != null && !request.getSobrenome().trim().isEmpty()) {
            nomeCompleto += " " + request.getSobrenome();
        }
        
        return new IdadeResponse(nomeCompleto, periodo.getYears(), periodo.getMonths(), periodo.getDays());
    }
}