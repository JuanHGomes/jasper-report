package org.example.jasperreportpoc.data.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@Document("cliente")
public class ClienteDocument {
    private String nome;
    private String cpf;
}
