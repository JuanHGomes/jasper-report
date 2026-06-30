package org.example.jasperreportpoc.data;

import org.example.jasperreportpoc.business.cliente.model.Cliente;
import org.example.jasperreportpoc.data.model.ClienteDocument;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {
    public Cliente toDomain(ClienteDocument document){
        return Cliente.builder()
                .nome(document.getNome())
                .cpf(document.getCpf())
                .build();
    }
}
