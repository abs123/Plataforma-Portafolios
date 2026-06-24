package com.pro.pap.mercados.dao;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.entity.PortafolioMovimientoDerivados;

@Repository
public interface PortafolioMovimientoDerivadosJPA extends JpaRepository<PortafolioMovimientoDerivados, Long>{

	public PortafolioMovimientoDerivados findByIdCRIMS(Long idCRIMS);
	
	public List<PortafolioMovimientoDerivados> findMovimientosByFechaOperacionAndIdentificadorModuloAndStatusIn(Date fechaOperacion, Short identificadorModulo, List<String> lsita);
	
	@Modifying
	@Query("UPDATE PortafolioMovimientoDerivados pm SET pm.tipoCambioResultadoPorCierre = :tipoCambio, pm.tipoCambioComision = :tipoCambio, pm.tipoCambioNominal = :tipoCambio WHERE pm.fechaOperacion = :fechaOperacion AND MonedaNominal = 'USD' AND pm.tipoCambioNominal = 1 ")
	void actualizarTipoCambio(@Param("tipoCambio") double tipoCambio,  @Param("fechaOperacion") Date fechaOperacion);
	
	@Query(value = "Select * from PortafolioMovimientoDerivados pm WHERE pm.fechaOperacion = :fechaOperacion AND MonedaNominal = 'USD' AND status in ('LIQUIDADA','CUSTODIO') ", nativeQuery = true)
	public List<PortafolioMovimientoDerivados> findMovimientosByFechaOperacionAndMonedaNominalAndTipoCambioNominal(@Param("fechaOperacion") Date fechaOperacion);
	
	public List<PortafolioMovimientoDerivados> findByFechaOperacionAndTipoValorInAndStatusNotInOrderById(Date fechaOperacion, String[] tipoValor,List<String>status);

	
}
