package br.edu.ifms.frameworks.bootdrive.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.edu.ifms.frameworks.bootdrive.model.Multa;
import br.edu.ifms.frameworks.bootdrive.repository.Carros;
import br.edu.ifms.frameworks.bootdrive.repository.Infracoes;
import br.edu.ifms.frameworks.bootdrive.service.MultaService;

@Controller
@RequestMapping("/multas")
public class MultaController {

    @Autowired
    private MultaService multaService;

    @Autowired
    private Carros carrosRepository;

    @Autowired
    private Infracoes infracoesRepository;

    @GetMapping
    public String listarMultas(Model model) {
        model.addAttribute("multas", multaService.listarTodas());
        model.addAttribute("multa", new Multa());
        model.addAttribute("carros", carrosRepository.findAll());
        model.addAttribute("infracoes", infracoesRepository.findAll());
        return "ListaMultas";
    }

    @PostMapping
    public String salvarMulta(Multa multa) {
        multaService.salvar(multa);
        return "redirect:/multas";
    }

    // ALTERADO AQUI: Mapeia tanto /multas/{id} quanto /multa/{id} para evitar erros de rota
    @GetMapping({("/{id}"), ("/multa/{id}")})
    public String editarMultaForm(@PathVariable("id") Integer id, Model model) {
        Multa multa = multaService.buscarPorId(id);
        model.addAttribute("multa", multa);
        model.addAttribute("carros", carrosRepository.findAll());
        model.addAttribute("infracoes", infracoesRepository.findAll());
        return "EditaMulta";
    }

    // Mesma coisa para a exclusão, aceitando as duas variações de caminho
    @GetMapping({("/deletar/{id}"), ("/multa/deletar/{id}")})
    public String excluirMulta(@PathVariable("id") Integer id) {
        multaService.excluir(id);
        return "redirect:/multas";
    }
}