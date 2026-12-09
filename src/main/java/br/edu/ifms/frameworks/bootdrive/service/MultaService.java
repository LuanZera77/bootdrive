package br.edu.ifms.frameworks.bootdrive.service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import br.edu.ifms.frameworks.bootdrive.model.Multa;
import br.edu.ifms.frameworks.bootdrive.repository.Multas;

@Service
public class MultaService {

    private final Multas multasRepository;

    public MultaService(Multas multasRepository) {
        this.multasRepository = multasRepository;
    }

    public List<Multa> listarTodas() {
        return multasRepository.findAll();
    }

    public void salvar(Multa multa) {
        if (multa.getPaga() == null) {
            multa.setPaga(false);
        }
        if (multa.getValorPago() == null) {
            multa.setValorPago(0.0);
        }
        multasRepository.save(multa);
    }

    public Multa buscarPorId(Integer id) {
        Optional<Multa> opt = multasRepository.findById(id);
        return opt.orElse(null);
    }

    public void excluir(Integer id) {
        multasRepository.deleteById(id);
    }

    public List<Multa> buscarPorPlaca(String placa) {
        if (placa == null || placa.isBlank()) {
            return List.of();
        }
        return multasRepository.findByCarroPlacaIgnoreCaseOrderByAnoDesc(placa.trim());
    }

    public void atualizarPagamento(Integer id, Double valorPago, LocalDate dataPagamento) {
        Multa multa = buscarPorId(id);
        if (multa == null) {
            return;
        }
        double pago = (valorPago != null) ? valorPago : 0.0;
        double valorInfracao = (multa.getInfracao() != null) ? multa.getInfracao().getValor() : 0.0;

        multa.setValorPago(pago);
        multa.setDataPagamento(dataPagamento);
        multa.setPaga(pago >= valorInfracao);
        multasRepository.save(multa);
    }

    public Map<String, Object> calcularResumoGeral(String placa, List<Multa> multas) {
        long totalMultas = multas.size();
        long pagas = multas.stream().filter(m -> Boolean.TRUE.equals(m.getPaga())).count();
        long pendentes = totalMultas - pagas;

        double valorTotal = multas.stream()
                .mapToDouble(m -> (m.getInfracao() != null) ? m.getInfracao().getValor() : 0.0)
                .sum();

        double valorPago = multas.stream()
                .mapToDouble(m -> (m.getValorPago() != null) ? m.getValorPago() : 0.0)
                .sum();

        double valorDevido = multas.stream()
                .mapToDouble(Multa::getValorDevido)
                .sum();

        int pontosPerdidos = multas.stream()
                .mapToInt(m -> (m.getInfracao() != null) ? m.getInfracao().getPontos() : 0)
                .sum();

        Map<String, Object> resumo = new LinkedHashMap<>();
        resumo.put("placa", placa != null ? placa.trim().toUpperCase() : "");
        resumo.put("totalMultas", totalMultas);
        resumo.put("pagas", pagas);
        resumo.put("pendentes", pendentes);
        resumo.put("valorTotal", valorTotal);
        resumo.put("valorPago", valorPago);
        resumo.put("valorDevido", valorDevido);
        resumo.put("pontosPerdidos", pontosPerdidos);
        return resumo;
    }

    public List<Map<String, Object>> calcularResumoPorAno(List<Multa> multas) {
        Map<String, List<Multa>> agrupadas = multas.stream()
                .collect(Collectors.groupingBy(m -> m.getAno() != null ? m.getAno() : "Sem Ano"));

        return agrupadas.entrySet().stream()
                .sorted(Map.Entry.<String, List<Multa>>comparingByKey(Comparator.reverseOrder()))
                .map(entry -> {
                    String ano = entry.getKey();
                    List<Multa> listaAno = entry.getValue();

                    double valorTotal = listaAno.stream()
                            .mapToDouble(m -> (m.getInfracao() != null) ? m.getInfracao().getValor() : 0.0)
                            .sum();
                    double valorPago = listaAno.stream()
                            .mapToDouble(m -> (m.getValorPago() != null) ? m.getValorPago() : 0.0)
                            .sum();
                    double valorDevido = listaAno.stream()
                            .mapToDouble(Multa::getValorDevido)
                            .sum();
                    int pontos = listaAno.stream()
                            .mapToInt(m -> (m.getInfracao() != null) ? m.getInfracao().getPontos() : 0)
                            .sum();

                    Map<String, Object> linha = new LinkedHashMap<>();
                    linha.put("ano", ano);
                    linha.put("quantidade", listaAno.size());
                    linha.put("valorTotal", valorTotal);
                    linha.put("valorPago", valorPago);
                    linha.put("valorDevido", valorDevido);
                    linha.put("pontos", pontos);
                    return linha;
                })
                .collect(Collectors.toList());
    }
}