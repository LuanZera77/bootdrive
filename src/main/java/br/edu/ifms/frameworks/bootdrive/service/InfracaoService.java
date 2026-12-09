package br.edu.ifms.frameworks.bootdrive.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.ifms.frameworks.bootdrive.model.Infracao;
import br.edu.ifms.frameworks.bootdrive.repository.Infracoes;

@Service
public class InfracaoService {

    @Autowired
    private Infracoes infracoesRepository;

    public List<Infracao> buscarTodos() {
        return infracoesRepository.findAll();
    }

    public Infracao salvar(Infracao infracao) {
        return infracoesRepository.save(infracao);
    }

    public Infracao procurar(Integer id) {
        return infracoesRepository.findById(id).orElse(null);
    }

    public void deletar(Integer id) {
        infracoesRepository.deleteById(id);
    }
}