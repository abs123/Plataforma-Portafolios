package com.pro.calculadoras.dao;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.pro.calculadoras.entity.MovimientosCovaf;

@Repository
public interface MovimientosCovafDAO {

	List<MovimientosCovaf> getMovimientosByFechaArchivo(Date fechaArchivo);

	List<MovimientosCovaf> getMovimientosSinTvByFechaArchivo(Date fechaArchivo);

	List<MovimientosCovaf> getMovimientosSinTvDesAgrupadosByFechaArchivo(Date fechaArchivo);

	List<MovimientosCovaf> getMovimientosAgrupadoByFechaArchivo(Date fechaArchivo);

}
