package com.pro.calculadoras.dao;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.pro.calculadoras.entity.CarteraLiquidadaCovaf;

@Repository
public interface CarteraLiquidadaCovafDAO {

	List<CarteraLiquidadaCovaf> getMovimientosByFechaArchivo(Date fechaArchivo);

	Boolean existenMasDeDosMovimientosByFechaArchivo(Date fechaArchivo);

}
