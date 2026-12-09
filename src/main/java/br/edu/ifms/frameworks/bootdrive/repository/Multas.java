package br.edu.ifms.frameworks.bootdrive.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.edu.ifms.frameworks.bootdrive.model.Multa;

@Repository
public interface Multas extends JpaRepository<Multa, Integer> {

    List<Multa> findByCarroPlacaIgnoreCaseOrderByAnoDesc(String placa);
}