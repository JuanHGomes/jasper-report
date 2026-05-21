package org.example.jasperreportpoc.business.contrato;

import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import org.example.jasperreportpoc.business.cliente.model.Cliente;
import org.example.jasperreportpoc.data.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ContratoService {
    private static final String NOME = "NOME";
    private static final String CPF = "CPF";

    private final ClienteRepository clienteRepository;

    public Byte[] gerarContrato(String cpf) {
        Map<String, Object> infosCliente = getInfoCliente(cpf);



    }
    private Map<String, Object> getInfoCliente(String cpf) {
        Cliente cliente = clienteRepository.findByCpf(cpf).get();

        Map<String, Object> infosCLiente = new HashMap<>();

        infosCLiente.put(NOME, cliente.getNome());
        infosCLiente.put(CPF, cliente.getCpf());

        return infosCLiente;
    }
}
