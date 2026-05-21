package org.example.jasperreportpoc.api;

import lombok.RequiredArgsConstructor;
import org.example.jasperreportpoc.business.contrato.ContratoService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("contratos/")
public class ContratoController {
    private final ContratoService contratoService;

    @PostMapping("novoContrato/cpf")
    public Byte[] gerarNovoContrato(@PathVariable String cpf){
        return contratoService.gerarContrato(cpf);
    }
}
