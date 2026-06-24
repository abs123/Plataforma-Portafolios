package com.pro.calculadoras.service;

import java.io.InputStream;
import java.util.Date;

public interface ExcelResumenService {

	

	Boolean cuentasContablesExcel(InputStream contable);

	Boolean listasIndividuales(InputStream partidas, Date fecha);

	Boolean listaBa(InputStream documentos, Date fecha);
}
