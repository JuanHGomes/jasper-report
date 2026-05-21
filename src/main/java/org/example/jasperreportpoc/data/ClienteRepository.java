package org.example.jasperreportpoc.data;

import org.example.jasperreportpoc.business.cliente.model.Cliente;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class ClienteRepository {
    public Optional<Cliente> findByCpf(String cpf);
}
