
package com.pro.pap.mercados.service.ws.derechos;

import java.math.BigDecimal;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.pro.pap.mercados.service.ws.derechos package. 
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
    private final static QName _DerechoAplicadoPOJONEmisora_QNAME = new QName("http://pojo.servicios", "NEmisora");
    private final static QName _DerechoAplicadoPOJODescTipoDerechoIngles_QNAME = new QName("http://pojo.servicios", "descTipoDerechoIngles");
    private final static QName _DerechoAplicadoPOJOSerie_QNAME = new QName("http://pojo.servicios", "serie");
    private final static QName _DerechoAplicadoPOJONTipoValor_QNAME = new QName("http://pojo.servicios", "NTipoValor");
    private final static QName _DerechoAplicadoPOJORazon_QNAME = new QName("http://pojo.servicios", "razon");
    private final static QName _DerechoAplicadoPOJOCliente_QNAME = new QName("http://pojo.servicios", "cliente");
    private final static QName _DerechoAplicadoPOJOIndCargoAbono_QNAME = new QName("http://pojo.servicios", "indCargoAbono");
    private final static QName _DerechoAplicadoPOJOImpuesto_QNAME = new QName("http://pojo.servicios", "impuesto");
    private final static QName _DerechoAplicadoPOJOCupon_QNAME = new QName("http://pojo.servicios", "cupon");
    private final static QName _DerechoAplicadoPOJOEstatus_QNAME = new QName("http://pojo.servicios", "estatus");
    private final static QName _DerechoAplicadoPOJOImporteBruto_QNAME = new QName("http://pojo.servicios", "importeBruto");
    private final static QName _DerechoAplicadoPOJOContrato_QNAME = new QName("http://pojo.servicios", "contrato");
    private final static QName _DerechoAplicadoPOJODescTipoDerecho_QNAME = new QName("http://pojo.servicios", "descTipoDerecho");
    private final static QName _DerechoAplicadoPOJOTipoDerecho_QNAME = new QName("http://pojo.servicios", "tipoDerecho");
    private final static QName _DerechoAplicadoPOJONCupon_QNAME = new QName("http://pojo.servicios", "NCupon");
    private final static QName _DerechoAplicadoPOJOImporteNeto_QNAME = new QName("http://pojo.servicios", "importeNeto");
    private final static QName _DerechoAplicadoPOJOTipoValor_QNAME = new QName("http://pojo.servicios", "tipoValor");
    private final static QName _DerechoAplicadoPOJOTitulosAdicionales_QNAME = new QName("http://pojo.servicios", "titulosAdicionales");
    private final static QName _DerechoAplicadoPOJOEmisora_QNAME = new QName("http://pojo.servicios", "emisora");
    private final static QName _DerechoAplicadoPOJOPorcentajeAmortizacion_QNAME = new QName("http://pojo.servicios", "porcentajeAmortizacion");
    private final static QName _DerechoAplicadoPOJOPrecio_QNAME = new QName("http://pojo.servicios", "precio");
    private final static QName _DerechoAplicadoPOJONSerie_QNAME = new QName("http://pojo.servicios", "NSerie");
    private final static QName _DerechoAplicadoPOJONTitulos_QNAME = new QName("http://pojo.servicios", "NTitulos");
    private final static QName _DerechoAplicadoPOJOTitulos_QNAME = new QName("http://pojo.servicios", "titulos");
    private final static QName _DerechoAplicadoPOJOPremio_QNAME = new QName("http://pojo.servicios", "premio");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.pro.pap.mercados.service.ws.derechos
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ArrayOfDerechoAplicadoPOJO }
     * 
     */
    public ArrayOfDerechoAplicadoPOJO createArrayOfDerechoAplicadoPOJO() {
        return new ArrayOfDerechoAplicadoPOJO();
    }

    /**
     * Create an instance of {@link DerechoAplicadoPOJO }
     * 
     */
    public DerechoAplicadoPOJO createDerechoAplicadoPOJO() {
        return new DerechoAplicadoPOJO();
    }

    /**
     * Create an instance of {@link EguardExcepcion }
     * 
     */
    public EguardExcepcion createEguardExcepcion() {
        return new EguardExcepcion();
    }

    /**
     * Create an instance of {@link GetDerechosAplicadosResponse }
     * 
     */
    public GetDerechosAplicadosResponse createGetDerechosAplicadosResponse() {
        return new GetDerechosAplicadosResponse();
    }

    /**
     * Create an instance of {@link GetDerechosAplicados }
     * 
     */
    public GetDerechosAplicados createGetDerechosAplicados() {
        return new GetDerechosAplicados();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link EguardExcepcion }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://interfaces.servicios", name = "EguardExcepcion")
    public JAXBElement<EguardExcepcion> createEguardExcepcion(EguardExcepcion value) {
        return new JAXBElement<EguardExcepcion>(_EguardExcepcion_QNAME, EguardExcepcion.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "NEmisora", scope = DerechoAplicadoPOJO.class)
    public JAXBElement<String> createDerechoAplicadoPOJONEmisora(String value) {
        return new JAXBElement<String>(_DerechoAplicadoPOJONEmisora_QNAME, String.class, DerechoAplicadoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "descTipoDerechoIngles", scope = DerechoAplicadoPOJO.class)
    public JAXBElement<String> createDerechoAplicadoPOJODescTipoDerechoIngles(String value) {
        return new JAXBElement<String>(_DerechoAplicadoPOJODescTipoDerechoIngles_QNAME, String.class, DerechoAplicadoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "serie", scope = DerechoAplicadoPOJO.class)
    public JAXBElement<String> createDerechoAplicadoPOJOSerie(String value) {
        return new JAXBElement<String>(_DerechoAplicadoPOJOSerie_QNAME, String.class, DerechoAplicadoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "NTipoValor", scope = DerechoAplicadoPOJO.class)
    public JAXBElement<String> createDerechoAplicadoPOJONTipoValor(String value) {
        return new JAXBElement<String>(_DerechoAplicadoPOJONTipoValor_QNAME, String.class, DerechoAplicadoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "razon", scope = DerechoAplicadoPOJO.class)
    public JAXBElement<BigDecimal> createDerechoAplicadoPOJORazon(BigDecimal value) {
        return new JAXBElement<BigDecimal>(_DerechoAplicadoPOJORazon_QNAME, BigDecimal.class, DerechoAplicadoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "cliente", scope = DerechoAplicadoPOJO.class)
    public JAXBElement<String> createDerechoAplicadoPOJOCliente(String value) {
        return new JAXBElement<String>(_DerechoAplicadoPOJOCliente_QNAME, String.class, DerechoAplicadoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "indCargoAbono", scope = DerechoAplicadoPOJO.class)
    public JAXBElement<String> createDerechoAplicadoPOJOIndCargoAbono(String value) {
        return new JAXBElement<String>(_DerechoAplicadoPOJOIndCargoAbono_QNAME, String.class, DerechoAplicadoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "impuesto", scope = DerechoAplicadoPOJO.class)
    public JAXBElement<BigDecimal> createDerechoAplicadoPOJOImpuesto(BigDecimal value) {
        return new JAXBElement<BigDecimal>(_DerechoAplicadoPOJOImpuesto_QNAME, BigDecimal.class, DerechoAplicadoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "cupon", scope = DerechoAplicadoPOJO.class)
    public JAXBElement<Integer> createDerechoAplicadoPOJOCupon(Integer value) {
        return new JAXBElement<Integer>(_DerechoAplicadoPOJOCupon_QNAME, Integer.class, DerechoAplicadoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "estatus", scope = DerechoAplicadoPOJO.class)
    public JAXBElement<String> createDerechoAplicadoPOJOEstatus(String value) {
        return new JAXBElement<String>(_DerechoAplicadoPOJOEstatus_QNAME, String.class, DerechoAplicadoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "importeBruto", scope = DerechoAplicadoPOJO.class)
    public JAXBElement<BigDecimal> createDerechoAplicadoPOJOImporteBruto(BigDecimal value) {
        return new JAXBElement<BigDecimal>(_DerechoAplicadoPOJOImporteBruto_QNAME, BigDecimal.class, DerechoAplicadoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "contrato", scope = DerechoAplicadoPOJO.class)
    public JAXBElement<Integer> createDerechoAplicadoPOJOContrato(Integer value) {
        return new JAXBElement<Integer>(_DerechoAplicadoPOJOContrato_QNAME, Integer.class, DerechoAplicadoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "descTipoDerecho", scope = DerechoAplicadoPOJO.class)
    public JAXBElement<String> createDerechoAplicadoPOJODescTipoDerecho(String value) {
        return new JAXBElement<String>(_DerechoAplicadoPOJODescTipoDerecho_QNAME, String.class, DerechoAplicadoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "tipoDerecho", scope = DerechoAplicadoPOJO.class)
    public JAXBElement<Integer> createDerechoAplicadoPOJOTipoDerecho(Integer value) {
        return new JAXBElement<Integer>(_DerechoAplicadoPOJOTipoDerecho_QNAME, Integer.class, DerechoAplicadoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "NCupon", scope = DerechoAplicadoPOJO.class)
    public JAXBElement<Integer> createDerechoAplicadoPOJONCupon(Integer value) {
        return new JAXBElement<Integer>(_DerechoAplicadoPOJONCupon_QNAME, Integer.class, DerechoAplicadoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "importeNeto", scope = DerechoAplicadoPOJO.class)
    public JAXBElement<BigDecimal> createDerechoAplicadoPOJOImporteNeto(BigDecimal value) {
        return new JAXBElement<BigDecimal>(_DerechoAplicadoPOJOImporteNeto_QNAME, BigDecimal.class, DerechoAplicadoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "tipoValor", scope = DerechoAplicadoPOJO.class)
    public JAXBElement<String> createDerechoAplicadoPOJOTipoValor(String value) {
        return new JAXBElement<String>(_DerechoAplicadoPOJOTipoValor_QNAME, String.class, DerechoAplicadoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Long }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "titulosAdicionales", scope = DerechoAplicadoPOJO.class)
    public JAXBElement<Long> createDerechoAplicadoPOJOTitulosAdicionales(Long value) {
        return new JAXBElement<Long>(_DerechoAplicadoPOJOTitulosAdicionales_QNAME, Long.class, DerechoAplicadoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "emisora", scope = DerechoAplicadoPOJO.class)
    public JAXBElement<String> createDerechoAplicadoPOJOEmisora(String value) {
        return new JAXBElement<String>(_DerechoAplicadoPOJOEmisora_QNAME, String.class, DerechoAplicadoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "porcentajeAmortizacion", scope = DerechoAplicadoPOJO.class)
    public JAXBElement<BigDecimal> createDerechoAplicadoPOJOPorcentajeAmortizacion(BigDecimal value) {
        return new JAXBElement<BigDecimal>(_DerechoAplicadoPOJOPorcentajeAmortizacion_QNAME, BigDecimal.class, DerechoAplicadoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "precio", scope = DerechoAplicadoPOJO.class)
    public JAXBElement<BigDecimal> createDerechoAplicadoPOJOPrecio(BigDecimal value) {
        return new JAXBElement<BigDecimal>(_DerechoAplicadoPOJOPrecio_QNAME, BigDecimal.class, DerechoAplicadoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "NSerie", scope = DerechoAplicadoPOJO.class)
    public JAXBElement<String> createDerechoAplicadoPOJONSerie(String value) {
        return new JAXBElement<String>(_DerechoAplicadoPOJONSerie_QNAME, String.class, DerechoAplicadoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Long }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "NTitulos", scope = DerechoAplicadoPOJO.class)
    public JAXBElement<Long> createDerechoAplicadoPOJONTitulos(Long value) {
        return new JAXBElement<Long>(_DerechoAplicadoPOJONTitulos_QNAME, Long.class, DerechoAplicadoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Long }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "titulos", scope = DerechoAplicadoPOJO.class)
    public JAXBElement<Long> createDerechoAplicadoPOJOTitulos(Long value) {
        return new JAXBElement<Long>(_DerechoAplicadoPOJOTitulos_QNAME, Long.class, DerechoAplicadoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "premio", scope = DerechoAplicadoPOJO.class)
    public JAXBElement<BigDecimal> createDerechoAplicadoPOJOPremio(BigDecimal value) {
        return new JAXBElement<BigDecimal>(_DerechoAplicadoPOJOPremio_QNAME, BigDecimal.class, DerechoAplicadoPOJO.class, value);
    }

}
