
package com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.interfaces;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.EguardExcepcion;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the servicios.interfaces package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _EguardExcepcion_QNAME = new QName("http://interfaces.servicios", "EguardExcepcion");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: servicios.interfaces
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link GetReporteFechaValor }
     * 
     */
    public GetReporteFechaValor createGetReporteFechaValor() {
        return new GetReporteFechaValor();
    }

    /**
     * Create an instance of {@link GetReporteOperacionesValoresResponse }
     * 
     */
    public GetReporteOperacionesValoresResponse createGetReporteOperacionesValoresResponse() {
        return new GetReporteOperacionesValoresResponse();
    }

    /**
     * Create an instance of {@link GetReportePosicionCarteraResponse }
     * 
     */
    public GetReportePosicionCarteraResponse createGetReportePosicionCarteraResponse() {
        return new GetReportePosicionCarteraResponse();
    }

    /**
     * Create an instance of {@link GetReporteOperacionesResponse }
     * 
     */
    public GetReporteOperacionesResponse createGetReporteOperacionesResponse() {
        return new GetReporteOperacionesResponse();
    }

    /**
     * Create an instance of {@link GetReporteOperacionesEfectivo }
     * 
     */
    public GetReporteOperacionesEfectivo createGetReporteOperacionesEfectivo() {
        return new GetReporteOperacionesEfectivo();
    }

    /**
     * Create an instance of {@link GetReportePosicionCartera }
     * 
     */
    public GetReportePosicionCartera createGetReportePosicionCartera() {
        return new GetReportePosicionCartera();
    }

    /**
     * Create an instance of {@link GetReporteFechaValorResponse }
     * 
     */
    public GetReporteFechaValorResponse createGetReporteFechaValorResponse() {
        return new GetReporteFechaValorResponse();
    }

    /**
     * Create an instance of {@link GetReporteOperacionesValores }
     * 
     */
    public GetReporteOperacionesValores createGetReporteOperacionesValores() {
        return new GetReporteOperacionesValores();
    }

    /**
     * Create an instance of {@link GetReporteOperaciones }
     * 
     */
    public GetReporteOperaciones createGetReporteOperaciones() {
        return new GetReporteOperaciones();
    }

    /**
     * Create an instance of {@link GetReporteOperacionesEfectivoResponse }
     * 
     */
    public GetReporteOperacionesEfectivoResponse createGetReporteOperacionesEfectivoResponse() {
        return new GetReporteOperacionesEfectivoResponse();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link EguardExcepcion }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://interfaces.servicios", name = "EguardExcepcion")
    public JAXBElement<EguardExcepcion> createEguardExcepcion(EguardExcepcion value) {
        return new JAXBElement<EguardExcepcion>(_EguardExcepcion_QNAME, EguardExcepcion.class, null, value);
    }

}
