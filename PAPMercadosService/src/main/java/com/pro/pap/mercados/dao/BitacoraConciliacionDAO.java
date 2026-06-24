package com.pro.pap.mercados.dao;

import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.entity.BitacoraConciliacion;

public interface BitacoraConciliacionDAO {

	List<BitacoraConciliacion> obtenerListaConciliacion(Date fechaConciliacion);

	List<BitacoraConciliacion> obtenerListaConciliacionFA(Date fechaAprobacion);

}
