package com.pro.calculadoras.dao;

import java.util.Date;
import java.util.List;



import com.pro.calculadoras.entity.Cartera24H;


 
public interface Cartera24HDAO {

	Double getCostoTotalAdquisicion(Date fecha, String cartera);

	List<Cartera24H> getCartera24ByFechaArchivo(Date fechaArchivo);

	List<Cartera24H> getCartera24DesagrupadoByFechaArchivo(Date fechaArchivo);

	Boolean existenMasDeDosMovimientosByFechaArchivo(Date fechaArchivo);

}
