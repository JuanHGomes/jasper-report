package org.example.jasperreportpoc.data.mongodb;

import org.example.jasperreportpoc.data.model.ClienteDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;
import java.util.UUID;

public interface ClienteDAOMongoImpl extends MongoRepository<ClienteDocument, UUID> {
    Optional<ClienteDocument> findByCpf(String cpf);
}
