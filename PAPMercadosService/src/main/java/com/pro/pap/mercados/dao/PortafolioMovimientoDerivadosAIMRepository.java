package com.pro.pap.mercados.dao;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.entity.PortafolioMovimientoDerivadosAIM;

@Repository("portafolioMovimientoDerivadosAIMRepository")
public interface PortafolioMovimientoDerivadosAIMRepository extends JpaRepository<PortafolioMovimientoDerivadosAIM, Long>{

	@Modifying
	@Query(value = "DELETE FROM PortafolioMovimientoderivadosAIM WHERE  FechaOperacion = :fechaOperacion AND linea is not null ", nativeQuery = true)
	public void deleteAllByFechaSistemaAndLinea(@Param("fechaOperacion") Date fechaOperacion);
	
	PortafolioMovimientoDerivadosAIM findByIdCrims(Long idCrims);
	
	@Query(value = "SELECT * FROM PortafolioMovimientoderivadosAIM WHERE FechaOperacion = :fechaOperacion AND linea is not null ", nativeQuery = true)
	List<PortafolioMovimientoDerivadosAIM> findByFechaOperacionAndLineaNotNull(@Param("fechaOperacion") Date fechaOperacion);
	
	PortafolioMovimientoDerivadosAIM findByCvePizarraFondoAndTipoValorAndContraparteAndMonedaAndFechaOperacionAndIdCrims(String cvePizarraFondo, String tipoValor, 
			String contraparte, String moneda, Date FechaOperacion, Long idCrims);
	
	@Modifying
	@Query("UPDATE PortafolioMovimientoDerivadosAIM pm SET pm.tipoCambio = :tipoCambio WHERE pm.fechaOperacion = :fechaOperacion AND pm.moneda = 'USD' AND pm.tipoCambio = 1 ")
	void actualizarTipoCambio(@Param("tipoCambio") double tipoCambio,  @Param("fechaOperacion") Date fechaOperacion);

	public List<PortafolioMovimientoDerivadosAIM> 
	findMovimientosByFechaOperacionAndIdentificadorModuloAndIdCrimsIn(Date fechaOperacion, Short identificadorModulo, List<Long> idsCrims);

	public List<PortafolioMovimientoDerivadosAIM> 
	findMovimientosByFechaOperacionAndIdentificadorModuloAndIdCrimsAndStatusInAndMoneda(Date fechaOperacion, Short identificadorModulo, Long idsCrims, String[] estatus, String moneda);

	@Modifying
	@Query(value ="Select * FROM PortafolioMovimientoDerivadosAIM pm  WHERE pm.fechaOperacion = :fechaOperacion AND pm.Moneda = 'USD' AND status in ('LIQUIDADA','CUSTODIO') ", nativeQuery = true)
	public List<PortafolioMovimientoDerivadosAIM> findMovimientosByFechaOperacionAndMonedaAndTipoCambio(@Param("fechaOperacion") Date fechaOperacion);

	public List<PortafolioMovimientoDerivadosAIM> findByFechaOperacionAndIdentificadorModuloAndStatusNotInOrderById(Date fechaOperacion, Short identificadorModulo,List<String> status);

	
	
}
