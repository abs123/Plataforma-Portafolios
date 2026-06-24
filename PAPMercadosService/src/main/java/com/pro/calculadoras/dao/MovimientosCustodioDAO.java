package com.pro.calculadoras.dao;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.pro.calculadoras.entity.MovimientosCustodio;

@Repository
public interface MovimientosCustodioDAO {

	List<MovimientosCustodio> getMovimientosByFechaArchivo(Date fechaArchivo);

}
