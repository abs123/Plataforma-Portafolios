package com.pro.calculadoras.service;
 
import java.util.Date;
import java.io.IOException;
import java.util.List;
import com.pro.calculadoras.vo.InstrumentosVO;
import com.pro.calculadoras.vo.PledgeDetailVO; 

public interface InstrumentosService {
	
	
	List<InstrumentosVO> getInstrumentos( );

	List<InstrumentosVO> getInstrumentosSum( );
	
	void insertInstPledge(InstrumentosVO instrumentosVO) throws Exception;
	
	void insertPledgeDetail(PledgeDetailVO pledgeDetailVO) throws Exception;
	
	void modificar(PledgeDetailVO pledgeDetailVO) throws Exception;
	
	void modificarInstr(InstrumentosVO instrumentosVO) throws Exception;

	void eliminar(PledgeDetailVO pledgeDetailVO) throws Exception ;

	void eliminarIns(InstrumentosVO instrumentosVO) throws Exception ;

	List<InstrumentosVO> getEmisoras(String tv);
	
	List<InstrumentosVO> getSeries(String tv, String emisora);

	List<String> getListTipoValor();

	List<String> getListEmisora(String tv);

	List<String> getListSerie(String tv, String emisora);

	Date getFecha(String tv, String emisora, String serie);
	
	int getTitulosCartera24H (String tv, String emisora, String serie);
	
	int getTitulosPledgeDet(String tv, String emisora, String serie);

	void enviarDatosACovaf() throws IOException;

	byte[] exportAsExcel() throws IOException;
	
}
