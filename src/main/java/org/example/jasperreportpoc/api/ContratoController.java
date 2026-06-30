package org.example.jasperreportpoc.api;

import lombok.RequiredArgsConstructor;
import org.example.jasperreportpoc.business.contrato.ContratoService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("contratos/")
public class ContratoController {
    private final ContratoService contratoService;

    @PostMapping("novoContrato/{cpf}")
    public ResponseEntity<byte[]> gerarNovoContrato(@PathVariable String cpf){
        byte[] pdf = contratoService.gerarContrato(cpf);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline, filename=contrato.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}
