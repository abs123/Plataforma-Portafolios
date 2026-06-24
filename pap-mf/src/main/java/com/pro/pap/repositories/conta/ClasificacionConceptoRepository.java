package com.pro.pap.repositories.conta;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pap.beans.conta.ClasificacionConcepto;

@Repository("clasificacionConceptoRepository")
public interface ClasificacionConceptoRepository extends JpaRepository<ClasificacionConcepto, Long>{

}
