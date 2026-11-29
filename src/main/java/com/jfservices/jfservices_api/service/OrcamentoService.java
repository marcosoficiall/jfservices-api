package com.jfservices.jfservices_api.service;

import com.jfservices.jfservices_api.model.Orcamento;
import com.jfservices.jfservices_api.repository.OrcamentoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OrcamentoService {

    private final OrcamentoRepository orcamentoRepository;

    public OrcamentoService(OrcamentoRepository orcamentoRepository) {
        this.orcamentoRepository = orcamentoRepository;
    }

    public List<Orcamento> buscarTodos() {
        return orcamentoRepository.findAll();
    }

    public Orcamento salvar(Orcamento orcamento) {
        if (orcamento.getStatus() == null || orcamento.getStatus().isEmpty()) {
            orcamento.setStatus("Novo");
        }
        return orcamentoRepository.save(orcamento);
    }
}
