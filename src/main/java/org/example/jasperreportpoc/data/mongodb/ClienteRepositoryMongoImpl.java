package org.example.jasperreportpoc.data.mongodb;

import lombok.RequiredArgsConstructor;
import org.example.jasperreportpoc.business.cliente.model.Cliente;
import org.example.jasperreportpoc.data.ClienteMapper;
import org.example.jasperreportpoc.data.ClienteRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ClienteRepositoryMongoImpl implements ClienteRepository {
    private final ClienteDAOMongoImpl daoMongoImpl;
    private final ClienteMapper mapper;

    public Optional<Cliente> findByCpf(String cpf){
        return daoMongoImpl.findByCpf(cpf)
                .map(mapper::toDomain);
    }
}
