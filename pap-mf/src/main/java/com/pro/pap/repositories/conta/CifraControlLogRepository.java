package com.pro.pap.repositories.conta;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pap.beans.conta.CifraControlLogDTO;

@Repository("cifraControlLogRepository")
public interface CifraControlLogRepository extends JpaRepository<CifraControlLogDTO, Long>{

}
