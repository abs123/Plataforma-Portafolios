package com.pro.calculadoras.service.impl;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.pro.calculadoras.dao.ConsultaInstrumentosDAO;
import com.pro.calculadoras.dao.ConsultaInstrumentosSumDAO;
import com.pro.calculadoras.entity.VectorAnalitico24HIns;
import com.pro.calculadoras.service.InstrumentosService;
import com.pro.calculadoras.vo.InstrumentosVO;
import com.pro.calculadoras.vo.PledgeDetailVO;
import com.pro.email.dao.entity.EventoCorreo;
import com.pro.email.service.EmailService;
import com.pro.pap.mercados.dao.InstrumentosDAO;
import com.pro.pap.mercados.dao.PledgeDetailDAO;
import com.pro.pap.mercados.entity.InstrumentoPledIns;
import com.pro.pap.mercados.entity.InstrumentoPledge;
import com.pro.pap.mercados.entity.InstrumentoPledgeDetail;
import com.pro.pap.mercados.entity.PledgeDetail;

@Service
public class InstrumentosServiceimpl implements InstrumentosService {

	@Autowired
	ConsultaInstrumentosDAO consultaInstrumentosDAO;

	@Autowired
	ConsultaInstrumentosSumDAO consultaInstrumentosSumDAO;

	@Autowired
	InstrumentosDAO instrumentosDAO;

	@Autowired
	PledgeDetailDAO pledgeDetailDAO;

	@Autowired
	@Qualifier(value="emailService")
	private EmailService emailService;

	@Override
	public List<InstrumentosVO> getInstrumentos() {
		List<InstrumentosVO> list = new ArrayList<InstrumentosVO>();
		List<VectorAnalitico24HIns> listIns = consultaInstrumentosDAO.buscaAllInstrumentos();

		for (VectorAnalitico24HIns cartera24H : listIns) {
			InstrumentosVO instrumentos = new InstrumentosVO();
			instrumentos.setEmisora(cartera24H.getEmisora());
			instrumentos.setSerie(cartera24H.getSerie());
			instrumentos.setTipoValor(cartera24H.getTv());
			instrumentos.setFechaVenc(cartera24H.getFechaVencimiento());

			list.add(instrumentos);
		}

		return list;
	}

	@Override
	public List<String> getListTipoValor() {
		return consultaInstrumentosDAO.buscaListTipoValor();
	}

	@Override
	public List<String> getListEmisora(String tv) {
		return consultaInstrumentosDAO.buscaListEmisora(tv);
	}

	@Override
	public List<String> getListSerie(String tv, String emisora) {
		return consultaInstrumentosDAO.buscaListSerie(tv, emisora);
	}

	@Override
	public Date getFecha(String tv, String emisora, String serie) {
		return consultaInstrumentosDAO.buscaFechaVencimiento(tv, emisora, serie);
	}

	@Override
	public int getTitulosCartera24H(String tv, String emisora, String serie) {

		return consultaInstrumentosDAO.titulosCartera24H(tv, emisora, serie);
	}

	@Override
	public int getTitulosPledgeDet(String tv, String emisora, String serie) {

		return consultaInstrumentosSumDAO.totalTitulosPD(tv, emisora, serie);
	}

	@Override
	public List<InstrumentosVO> getEmisoras(String tv) {
		List<InstrumentosVO> list = new ArrayList<InstrumentosVO>();
		List<VectorAnalitico24HIns> listIns = consultaInstrumentosDAO.buscaAllEmisoras(tv);
		for (VectorAnalitico24HIns cartera24H : listIns) {
			InstrumentosVO instrumentos = new InstrumentosVO();
			instrumentos.setEmisora(cartera24H.getEmisora());
			instrumentos.setSerie(cartera24H.getSerie());
			instrumentos.setTipoValor(cartera24H.getTv());
			instrumentos.setFechaVenc(cartera24H.getFechaVencimiento());

			list.add(instrumentos);
		}

		return list;
	}

	@Override
	public List<InstrumentosVO> getSeries(String tv, String emisora) {
		List<InstrumentosVO> list = new ArrayList<InstrumentosVO>();
		List<VectorAnalitico24HIns> listIns = consultaInstrumentosDAO.buscaAllSeries(tv, emisora);
		for (VectorAnalitico24HIns cartera24H : listIns) {
			InstrumentosVO instrumentos = new InstrumentosVO();
			instrumentos.setEmisora(cartera24H.getEmisora());
			instrumentos.setSerie(cartera24H.getSerie());
			instrumentos.setTipoValor(cartera24H.getTv());
			instrumentos.setFechaVenc(cartera24H.getFechaVencimiento());

			list.add(instrumentos);
		}

		return list;
	}

	@Override
	public List<InstrumentosVO> getInstrumentosSum() {
		List<InstrumentosVO> list = new ArrayList<InstrumentosVO>();
		List<InstrumentoPledge> listIns = consultaInstrumentosSumDAO.buscaAllInstrumentosSum();

		if (listIns != null && listIns.size() > 0) {

			for (InstrumentoPledge listInst : listIns) {

				InstrumentosVO instrumentos = new InstrumentosVO();
				instrumentos.setEmisora(listInst.getEmisora());
				instrumentos.setSerie(listInst.getSerie());
				instrumentos.setTipoValor(listInst.getTipoValor());
				instrumentos.setTotal(listInst.getTotal());
				instrumentos.setIdInstrumento(listInst.getIdInstrumento());
				instrumentos.setFechaVenc(listInst.getFechaVen());
				instrumentos.setFechaPeriodoInversion(listInst.getFechaPeriodoInversion());

				instrumentos.setMontoComp(listInst.getMontoComp());
				instrumentos.setMontoInicial(listInst.getMontoInicial());
				instrumentos.setSuscripcion(listInst.getSuscripcion());

				List<PledgeDetail> detailInstr = consultaInstrumentosSumDAO
						.buscaAllInstrumentosDetail(listInst.getIdInstrumento());
				List<PledgeDetailVO> detailInstrD = new ArrayList<PledgeDetailVO>();
				for (PledgeDetail listInstDe : detailInstr) {

					PledgeDetailVO pledgeDetailVO = new PledgeDetailVO();
					pledgeDetailVO.setTipoValor2(listInstDe.getTipoValor2());
					pledgeDetailVO.setEmisora2(listInstDe.getEmisora2());
					pledgeDetailVO.setSerie2(listInstDe.getSerie2());
					pledgeDetailVO.setQry(listInstDe.getQry());
					pledgeDetailVO.setId(listInstDe.getIdpledgeD());
					pledgeDetailVO.setIdInstrumento(listInstDe.getInstrumento());
					pledgeDetailVO.setFechaVenc(listInstDe.getFechaVen());

					detailInstrD.add(pledgeDetailVO);

				}

				instrumentos.setDetailInstr(detailInstrD);
				list.add(instrumentos);
			}
		}
		return list;
	}

	@Override
	public void insertInstPledge(InstrumentosVO instrumentosVO) throws Exception {

		InstrumentoPledIns instrumentos = new InstrumentoPledIns();
		instrumentos.setEmisora(instrumentosVO.getEmisora());
		instrumentos.setTipoValor(instrumentosVO.getTipoValor());
		instrumentos.setSerie(instrumentosVO.getSerie());
		instrumentos.setFechaVen(instrumentosVO.getFechaVenc());
		instrumentos.setFechaPeriodoInversion(instrumentosVO.getFechaPeriodoInversion());
		instrumentos.setMontoComp(instrumentosVO.getMontoComp());
		instrumentos.setMontoInicial(instrumentosVO.getMontoInicial());
		instrumentos.setSuscripcion(instrumentosVO.getSuscripcion());

		instrumentosDAO.guardar(instrumentos);

	}

	@Override
	public void insertPledgeDetail(PledgeDetailVO pledgeDetailVO) throws Exception {

		PledgeDetail pledgedetails = new PledgeDetail();
		pledgedetails.setEmisora2(pledgeDetailVO.getEmisora2());
		pledgedetails.setTipoValor2(pledgeDetailVO.getTipoValor2());
		pledgedetails.setSerie2(pledgeDetailVO.getSerie2());
		pledgedetails.setInstrumento(pledgeDetailVO.getIdInstrumento());
		pledgedetails.setQry(pledgeDetailVO.getQry());
		pledgedetails.setFechaVen(pledgeDetailVO.getFechaVenc());

		pledgeDetailDAO.guardar(pledgedetails);

	}

	@Override
	public void modificar(PledgeDetailVO pledgeDetailVO) throws Exception {

		PledgeDetail pledgedetails = new PledgeDetail();
		pledgedetails.setIdpledgeD(pledgeDetailVO.getId());
		pledgedetails.setEmisora2(pledgeDetailVO.getEmisora2());
		pledgedetails.setTipoValor2(pledgeDetailVO.getTipoValor2());
		pledgedetails.setSerie2(pledgeDetailVO.getSerie2());
		pledgedetails.setInstrumento(pledgeDetailVO.getIdInstrumento());
		pledgedetails.setQry(pledgeDetailVO.getQry());
		pledgedetails.setFechaVen(pledgeDetailVO.getFechaVenc());
		pledgeDetailDAO.guardar(pledgedetails);

	}

	@Override
	public void modificarInstr(InstrumentosVO instrumentosVO) throws Exception {

		InstrumentoPledIns instrumentos = new InstrumentoPledIns();
		instrumentos.setIdInstrumento(instrumentosVO.getIdInstrumento());
		instrumentos.setEmisora(instrumentosVO.getEmisora());
		instrumentos.setTipoValor(instrumentosVO.getTipoValor());
		instrumentos.setSerie(instrumentosVO.getSerie());
		instrumentos.setFechaVen(instrumentosVO.getFechaVenc());
		instrumentos.setFechaPeriodoInversion(instrumentosVO.getFechaPeriodoInversion());
		instrumentos.setMontoComp(instrumentosVO.getMontoComp());
		instrumentos.setMontoInicial(instrumentosVO.getMontoInicial());
		instrumentos.setSuscripcion(instrumentosVO.getSuscripcion());
		instrumentosDAO.guardar(instrumentos);

	}

	@Override
	public void eliminar(PledgeDetailVO pledgeDetailVO) throws Exception {
		PledgeDetail pledgedetails = new PledgeDetail();
		pledgedetails.setIdpledgeD(pledgeDetailVO.getId());
		pledgedetails.setEmisora2(pledgeDetailVO.getEmisora2());
		pledgedetails.setTipoValor2(pledgeDetailVO.getTipoValor2());
		pledgedetails.setSerie2(pledgeDetailVO.getSerie2());
		pledgedetails.setInstrumento(pledgeDetailVO.getIdInstrumento());
		pledgedetails.setQry(pledgeDetailVO.getQry());

		pledgeDetailDAO.eliminar(pledgedetails);

	}

	@Override
	public void eliminarIns(InstrumentosVO instrumentosVO) throws Exception {

		InstrumentoPledIns pledgedetails = new InstrumentoPledIns();
		pledgedetails.setIdInstrumento(instrumentosVO.getIdInstrumento());

		instrumentosDAO.eliminar(pledgedetails);

	}

	@Override
	public void enviarDatosACovaf() throws IOException {
		List<VectorAnalitico24HIns> datos = pledgeDetailDAO.getDatosAEnviarCovaf();

		Workbook workbook = new XSSFWorkbook();
		Sheet firstSheet = workbook.createSheet();
		int contFila = 0;

		CellStyle backgroundStyleH = workbook.createCellStyle();

		backgroundStyleH.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		Font fontH = workbook.createFont();
		fontH.setColor(HSSFColor.HSSFColorPredefined.WHITE.getIndex());

		backgroundStyleH.setFont(fontH);
		backgroundStyleH.setAlignment( HorizontalAlignment.JUSTIFY);
		backgroundStyleH.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		Row row1 = firstSheet.createRow(contFila);
		Cell celda;
		String[] titulos = { "tipo valor", "emisora", "serie", "Qty" };

		for (int e = 0; e < titulos.length; e++) {
			celda = row1.createCell(e);
			celda.setCellValue(titulos[e]);

			celda.setCellStyle(backgroundStyleH);
		}

		contFila = 1;

		for (VectorAnalitico24HIns vectorAnalitico24HIns : datos) {

			Row row = firstSheet.createRow(contFila);
			row.createCell(0).setCellValue(vectorAnalitico24HIns.getTv());
			row.createCell(1).setCellValue(vectorAnalitico24HIns.getEmisora());
			row.createCell(2).setCellValue(vectorAnalitico24HIns.getSerie());
			row.createCell(3).setCellValue(vectorAnalitico24HIns.getTitulos());

			contFila++;
		}

		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		workbook.write(baos);
		workbook.close();
		baos.close();

		Map<String, String> parametros = new HashMap<String, String>();

		Map<String, String> mapaParametros = new HashMap<String, String>();
		mapaParametros.put("usuario", "jl");
		mapaParametros.put("password", "sss");
		emailService.sendEmailByEventoCorreoSetAdjuntoE(EventoCorreo.ENVIO_COVAF_PLEDGE, parametros, null, null,
				baos.toByteArray(), "instrumentos_pledge.xlsx");

		emailService.run();

	}

	@Override
	public byte[] exportAsExcel() throws IOException {

		List<InstrumentoPledgeDetail> listainstrumentos = consultaInstrumentosSumDAO.AllInstrumentosDetail();

		Workbook workbook = new XSSFWorkbook();
		Sheet firstSheet = workbook.createSheet();
		int contFila = 0;
		CellStyle backgroundStyle = workbook.createCellStyle();

		backgroundStyle.setFillForegroundColor(IndexedColors.WHITE.getIndex());
		Font font = workbook.createFont();
		font.setColor(HSSFColor.HSSFColorPredefined.BLACK.getIndex());

		backgroundStyle.setFont(font);
		backgroundStyle.setAlignment(HorizontalAlignment.CENTER);
		backgroundStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		CellStyle backgroundStyleH = workbook.createCellStyle();

		backgroundStyleH.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		Font fontH = workbook.createFont();
		fontH.setColor(HSSFColor.HSSFColorPredefined.WHITE.getIndex());

		backgroundStyleH.setFont(fontH);
		backgroundStyleH.setAlignment(HorizontalAlignment.CENTER);
		backgroundStyleH.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		long sum = 0;

		Row row1 = firstSheet.createRow(contFila);
		Cell celda;
		String[] titulos = { "TV", "EMISORA", "SERIE", "MONTO COMP", "MONTO INICIAL", "SUSCRIPCIONES",
				"MONTO INICIAL+ SUSCRIPCIONES", "COMPROMETIDO RESTANTE", "FIN PERIODO INVERSION", "FECHA VENCIMIENTO",
				"PERIODO INVERSION RESTANTE", "INVERSION X AÑO", "BONO EN GARANTIA", "TITULOS EN CARANTIA" };

		for (int e = 0; e < titulos.length; e++) {
			celda = row1.createCell(e);
			celda.setCellValue(titulos[e]);

			celda.setCellStyle(backgroundStyleH);
		}

		contFila = 1;

		for (InstrumentoPledgeDetail listInst : listainstrumentos) {

			Row row = firstSheet.createRow(contFila);

			Cell tv = row.createCell(0);
			tv.setCellValue(listInst.getTipoValor());
			tv.setCellStyle(backgroundStyle);

			Cell emisora = row.createCell(1);
			emisora.setCellValue(listInst.getEmisora());
			emisora.setCellStyle(backgroundStyle);

			Cell serie = row.createCell(2);
			serie.setCellValue(listInst.getSerie());
			serie.setCellStyle(backgroundStyle);

			listInst.getEmisora();
			listInst.getSerie();
			listInst.getTipoValor();

			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			String date = formatter.format(new Date());
			double dias = 0;
			try {

				dias = (double) ((listInst.getFechaPeriodoInversion().getTime() - formatter.parse(date).getTime())
						/ 86400000);

			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			Cell montoComp = row.createCell(3);
			montoComp.setCellValue(listInst.getMontoComp());
			montoComp.setCellStyle(backgroundStyle);

			Cell montoInicial = row.createCell(4);
			montoInicial.setCellValue(listInst.getMontoInicial());
			montoInicial.setCellStyle(backgroundStyle);

			Cell suscripcion = row.createCell(5);
			suscripcion.setCellValue(listInst.getSuscripcion());
			suscripcion.setCellStyle(backgroundStyle);

			listInst.setMontoIniSuscrip(listInst.getMontoInicial() + listInst.getSuscripcion());

			Cell montoIniSuscrip = row.createCell(6);
			montoIniSuscrip.setCellValue(listInst.getMontoIniSuscrip());
			montoIniSuscrip.setCellStyle(backgroundStyle);

			listInst.setCompResta((int) listInst.getMontoComp() - listInst.getMontoIniSuscrip());

			Cell compResta = row.createCell(7);
			compResta.setCellValue(listInst.getCompResta());
			compResta.setCellStyle(backgroundStyle);

			listInst.setPeriodoInvrestante((int) (dias / 365));

			SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy");

			Cell fechaVen = row.createCell(8);

			fechaVen.setCellValue(format.format(listInst.getFechaPeriodoInversion()));
			fechaVen.setCellStyle(backgroundStyle);

			Cell fechaPeriodoIn = row.createCell(9);
			fechaPeriodoIn.setCellValue(format.format(listInst.getFechaVenc()));
			fechaPeriodoIn.setCellStyle(backgroundStyle);

			Cell periodoInvrestante = row.createCell(10);
			periodoInvrestante.setCellValue(listInst.getPeriodoInvrestante());
			periodoInvrestante.setCellStyle(backgroundStyle);

			listInst.setInversionAnio((int) listInst.getCompResta() / listInst.getPeriodoInvrestante());

			Cell inversionAnio = row.createCell(11);
			inversionAnio.setCellValue(listInst.getInversionAnio());
			inversionAnio.setCellStyle(backgroundStyle);

			listInst.setTitulosGarantia((long) (listInst.getInversionAnio() * 10000));

			Cell bonoGarantia = row.createCell(12);
			bonoGarantia
					.setCellValue(listInst.getTipoValor2() + "-" + listInst.getEmisora2() + "-" + listInst.getSerie2());
			bonoGarantia.setCellStyle(backgroundStyle);

			Cell titulosGarantia = row.createCell(13);
			titulosGarantia.setCellValue(listInst.getTitulosGarantia());
			titulosGarantia.setCellStyle(backgroundStyle);

			sum = sum + listInst.getTitulosGarantia();

			contFila++;

		}

		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		workbook.write(baos);
		workbook.close();
		baos.close();

		return baos.toByteArray();
	}

}
