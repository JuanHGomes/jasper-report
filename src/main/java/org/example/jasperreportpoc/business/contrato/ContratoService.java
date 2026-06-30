package org.example.jasperreportpoc.business.contrato;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import org.example.jasperreportpoc.business.cliente.model.Cliente;
import org.example.jasperreportpoc.data.ClienteRepository;
import org.springframework.stereotype.Service;
import java.io.InputStream;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class ContratoService {
    private static final String NOME = "nome";
    private static final String CPF = "cpf";

    private final ClienteRepository clienteRepository;

    public byte[] gerarContrato(String cpf) {
        try {
            Map<String, Object> infosCliente = getInfoCliente(cpf);

            if(infosCliente.isEmpty()){
                log.warn("Não foi possível encontrar informações do cliente");
                return null;
            }

            log.info("Dados do cliente encontrados: {}", infosCliente.get(NOME));

            InputStream jasperReportContrato = getClass().getResourceAsStream("/reports/jasper-poc.jasper");
            JasperPrint  jasperPrint = JasperFillManager.fillReport(jasperReportContrato, infosCliente, new JREmptyDataSource());

            return JasperExportManager.exportReportToPdf(jasperPrint);
        } catch (JRException e) {
            log.error("Erro ao gerar contrato: {}", e);
            return null;
        }
    }

    private Map<String, Object> getInfoCliente(String cpf) {
        Optional<Cliente> clienteOptional = clienteRepository.findByCpf(cpf);

        if(clienteOptional.isEmpty()){
            log.warn("Cliente com o CPF {} não encontrado", cpf);
            return new HashMap<>();
        }

        Cliente cliente = clienteOptional.get();

        log.info("Cliente com CPF {} encontrado", cliente.getCpf());


        Map<String, Object> infosCLiente = new HashMap<>();

        infosCLiente.put(NOME, cliente.getNome());
        infosCLiente.put(CPF, cliente.getCpf());

        return infosCLiente;
    }
}
