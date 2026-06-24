package com.pro.calculadoras.dao;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.pro.calculadoras.entity.PositionCovaf;

@Repository
public interface PositionCovafDAO {

	List<PositionCovaf> getMovimientosByFechaArchivo(Date fechaArchivo);

}
