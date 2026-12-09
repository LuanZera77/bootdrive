package br.edu.ifms.frameworks.bootdrive.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.edu.ifms.frameworks.bootdrive.model.Multa;
import br.edu.ifms.frameworks.bootdrive.service.MultaService;

@Controller
public class RelatorioMultasController {

    @Autowired
    private MultaService multaService;

    @GetMapping("/relatorio-multas")
    public String abrirRelatorio(Model model) {
        model.addAttribute("placa", "");
        model.addAttribute("buscou", false);
        return "relatorio-multas";
    }

    @GetMapping("/relatorio-multas/buscar")
    public String buscarPorPlaca(@RequestParam(name = "placa", required = false) String placa, Model model) {
        List<Multa> multas = multaService.buscarPorPlaca(placa);
        model.addAttribute("placa", placa != null ? placa.trim().toUpperCase() : "");
        model.addAttribute("buscou", true);
        model.addAttribute("multas", multas);
        model.addAttribute("resumoGeral", multaService.calcularResumoGeral(placa, multas));
        model.addAttribute("resumoPorAno", multaService.calcularResumoPorAno(multas));
        return "relatorio-multas";
    }

    @GetMapping("/multas/pagamento/{id}")
    public String abrirPagamento(@PathVariable("id") Integer id, Model model) {
        Multa multa = multaService.buscarPorId(id);
        if (multa == null) {
            return "redirect:/relatorio-multas";
        }
        if (multa.getDataPagamento() == null) {
            multa.setDataPagamento(LocalDate.now());
        }
        model.addAttribute("multa", multa);
        return "pagamento-multa";
    }

    @PostMapping("/multas/pagamento/salvar")
    public String salvarPagamento(
            @RequestParam("id") Integer id,
            @RequestParam("valorPago") Double valorPago,
            @RequestParam(name = "dataPagamento", required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate dataPagamento,
            RedirectAttributes redirectAttributes) {

        Multa multa = multaService.buscarPorId(id);
        String placa = (multa != null && multa.getCarro() != null) ? multa.getCarro().getPlaca() : "";

        multaService.atualizarPagamento(id, valorPago, dataPagamento);
        redirectAttributes.addAttribute("placa", placa);
        return "redirect:/relatorio-multas/buscar";
    }
}