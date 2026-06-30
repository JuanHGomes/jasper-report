package org.example.jasperreportpoc.data;

import org.example.jasperreportpoc.business.cliente.model.Cliente;
import java.util.Optional;


public interface ClienteRepository {

    public Optional<Cliente> findByCpf(String cpf);
}
