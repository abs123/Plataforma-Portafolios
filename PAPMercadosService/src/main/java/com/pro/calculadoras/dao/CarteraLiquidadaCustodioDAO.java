package com.pro.calculadoras.dao;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.pro.calculadoras.entity.CarteraLiquidadaCustodio;

@Repository
public interface CarteraLiquidadaCustodioDAO {

	List<CarteraLiquidadaCustodio> getMovimientosByFechaArchivo(Date fechaArchivo);
	
	List<CarteraLiquidadaCustodio> getMovimientosByFechaArchivoposteriorCambio1ISP(Date fechaArchivo);


}
