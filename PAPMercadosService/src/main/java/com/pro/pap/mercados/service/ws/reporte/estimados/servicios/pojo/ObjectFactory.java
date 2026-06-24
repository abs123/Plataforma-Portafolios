
package com.pro.pap.mercados.service.ws.reporte.estimados.servicios.pojo;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the servicios.pojo package. 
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

    private final static QName _RepEstimadosPOJOESTIMADOBRUTO_QNAME = new QName("http://pojo.servicios", "ESTIMADOBRUTO");
    private final static QName _RepEstimadosPOJOUDI_QNAME = new QName("http://pojo.servicios", "UDI");
    private final static QName _RepEstimadosPOJONOMBRECTA_QNAME = new QName("http://pojo.servicios", "NOMBRECTA");
    private final static QName _RepEstimadosPOJOTIPOCAMBIO_QNAME = new QName("http://pojo.servicios", "TIPOCAMBIO");
    private final static QName _RepEstimadosPOJOIMPUESTOMERORI_QNAME = new QName("http://pojo.servicios", "IMPUESTO_MER_ORI");
    private final static QName _RepEstimadosPOJOPLAZO_QNAME = new QName("http://pojo.servicios", "PLAZO");
    private final static QName _RepEstimadosPOJOEMISORASERIE_QNAME = new QName("http://pojo.servicios", "EMISORASERIE");
    private final static QName _RepEstimadosPOJOIMPUESTO_QNAME = new QName("http://pojo.servicios", "IMPUESTO");
    private final static QName _RepEstimadosPOJOFACTORAMORT_QNAME = new QName("http://pojo.servicios", "FACTOR_AMORT");
    private final static QName _RepEstimadosPOJOPAGODIVISA_QNAME = new QName("http://pojo.servicios", "PAGODIVISA");
    private final static QName _RepEstimadosPOJOTIPOVALOR_QNAME = new QName("http://pojo.servicios", "TIPOVALOR");
    private final static QName _RepEstimadosPOJOCUENTA_QNAME = new QName("http://pojo.servicios", "CUENTA");
    private final static QName _RepEstimadosPOJORAZONPAGO_QNAME = new QName("http://pojo.servicios", "RAZONPAGO");
    private final static QName _RepEstimadosPOJOPOSICION_QNAME = new QName("http://pojo.servicios", "POSICION");
    private final static QName _RepEstimadosPOJOCLIENTE_QNAME = new QName("http://pojo.servicios", "CLIENTE");
    private final static QName _RepEstimadosPOJOISIN_QNAME = new QName("http://pojo.servicios", "ISIN");
    private final static QName _RepEstimadosPOJONVOVALORNOM_QNAME = new QName("http://pojo.servicios", "NVOVALORNOM");
    private final static QName _RepEstimadosPOJOESTIMADONETO_QNAME = new QName("http://pojo.servicios", "ESTIMADONETO");
    private final static QName _RepEstimadosPOJOEVENTO_QNAME = new QName("http://pojo.servicios", "EVENTO");
    private final static QName _RepEstimadosPOJOPRECIOMERC_QNAME = new QName("http://pojo.servicios", "PRECIOMERC");
    private final static QName _RepEstimadosPOJOTITULOSAMORTIZAR_QNAME = new QName("http://pojo.servicios", "TITULOS_AMORTIZAR");
    private final static QName _RepEstimadosPOJOTASAINTERES_QNAME = new QName("http://pojo.servicios", "TASAINTERES");
    private final static QName _RepEstimadosPOJOVALORNOMINAL_QNAME = new QName("http://pojo.servicios", "VALORNOMINAL");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: servicios.pojo
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ArrayOfRepEstimadosPOJO }
     * 
     */
    public ArrayOfRepEstimadosPOJO createArrayOfRepEstimadosPOJO() {
        return new ArrayOfRepEstimadosPOJO();
    }

    /**
     * Create an instance of {@link RepEstimadosPOJO }
     * 
     */
    public RepEstimadosPOJO createRepEstimadosPOJO() {
        return new RepEstimadosPOJO();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Double }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "ESTIMADOBRUTO", scope = RepEstimadosPOJO.class)
    public JAXBElement<Double> createRepEstimadosPOJOESTIMADOBRUTO(Double value) {
        return new JAXBElement<Double>(_RepEstimadosPOJOESTIMADOBRUTO_QNAME, Double.class, RepEstimadosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Double }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "UDI", scope = RepEstimadosPOJO.class)
    public JAXBElement<Double> createRepEstimadosPOJOUDI(Double value) {
        return new JAXBElement<Double>(_RepEstimadosPOJOUDI_QNAME, Double.class, RepEstimadosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "NOMBRECTA", scope = RepEstimadosPOJO.class)
    public JAXBElement<String> createRepEstimadosPOJONOMBRECTA(String value) {
        return new JAXBElement<String>(_RepEstimadosPOJONOMBRECTA_QNAME, String.class, RepEstimadosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Double }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "TIPOCAMBIO", scope = RepEstimadosPOJO.class)
    public JAXBElement<Double> createRepEstimadosPOJOTIPOCAMBIO(Double value) {
        return new JAXBElement<Double>(_RepEstimadosPOJOTIPOCAMBIO_QNAME, Double.class, RepEstimadosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Double }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "IMPUESTO_MER_ORI", scope = RepEstimadosPOJO.class)
    public JAXBElement<Double> createRepEstimadosPOJOIMPUESTOMERORI(Double value) {
        return new JAXBElement<Double>(_RepEstimadosPOJOIMPUESTOMERORI_QNAME, Double.class, RepEstimadosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "PLAZO", scope = RepEstimadosPOJO.class)
    public JAXBElement<Integer> createRepEstimadosPOJOPLAZO(Integer value) {
        return new JAXBElement<Integer>(_RepEstimadosPOJOPLAZO_QNAME, Integer.class, RepEstimadosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "EMISORASERIE", scope = RepEstimadosPOJO.class)
    public JAXBElement<String> createRepEstimadosPOJOEMISORASERIE(String value) {
        return new JAXBElement<String>(_RepEstimadosPOJOEMISORASERIE_QNAME, String.class, RepEstimadosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Double }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "IMPUESTO", scope = RepEstimadosPOJO.class)
    public JAXBElement<Double> createRepEstimadosPOJOIMPUESTO(Double value) {
        return new JAXBElement<Double>(_RepEstimadosPOJOIMPUESTO_QNAME, Double.class, RepEstimadosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Double }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "FACTOR_AMORT", scope = RepEstimadosPOJO.class)
    public JAXBElement<Double> createRepEstimadosPOJOFACTORAMORT(Double value) {
        return new JAXBElement<Double>(_RepEstimadosPOJOFACTORAMORT_QNAME, Double.class, RepEstimadosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Double }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "PAGODIVISA", scope = RepEstimadosPOJO.class)
    public JAXBElement<Double> createRepEstimadosPOJOPAGODIVISA(Double value) {
        return new JAXBElement<Double>(_RepEstimadosPOJOPAGODIVISA_QNAME, Double.class, RepEstimadosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "TIPOVALOR", scope = RepEstimadosPOJO.class)
    public JAXBElement<String> createRepEstimadosPOJOTIPOVALOR(String value) {
        return new JAXBElement<String>(_RepEstimadosPOJOTIPOVALOR_QNAME, String.class, RepEstimadosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "CUENTA", scope = RepEstimadosPOJO.class)
    public JAXBElement<Integer> createRepEstimadosPOJOCUENTA(Integer value) {
        return new JAXBElement<Integer>(_RepEstimadosPOJOCUENTA_QNAME, Integer.class, RepEstimadosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Double }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "RAZONPAGO", scope = RepEstimadosPOJO.class)
    public JAXBElement<Double> createRepEstimadosPOJORAZONPAGO(Double value) {
        return new JAXBElement<Double>(_RepEstimadosPOJORAZONPAGO_QNAME, Double.class, RepEstimadosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Long }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "POSICION", scope = RepEstimadosPOJO.class)
    public JAXBElement<Long> createRepEstimadosPOJOPOSICION(Long value) {
        return new JAXBElement<Long>(_RepEstimadosPOJOPOSICION_QNAME, Long.class, RepEstimadosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "CLIENTE", scope = RepEstimadosPOJO.class)
    public JAXBElement<String> createRepEstimadosPOJOCLIENTE(String value) {
        return new JAXBElement<String>(_RepEstimadosPOJOCLIENTE_QNAME, String.class, RepEstimadosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "ISIN", scope = RepEstimadosPOJO.class)
    public JAXBElement<String> createRepEstimadosPOJOISIN(String value) {
        return new JAXBElement<String>(_RepEstimadosPOJOISIN_QNAME, String.class, RepEstimadosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Double }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "NVOVALORNOM", scope = RepEstimadosPOJO.class)
    public JAXBElement<Double> createRepEstimadosPOJONVOVALORNOM(Double value) {
        return new JAXBElement<Double>(_RepEstimadosPOJONVOVALORNOM_QNAME, Double.class, RepEstimadosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Double }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "ESTIMADONETO", scope = RepEstimadosPOJO.class)
    public JAXBElement<Double> createRepEstimadosPOJOESTIMADONETO(Double value) {
        return new JAXBElement<Double>(_RepEstimadosPOJOESTIMADONETO_QNAME, Double.class, RepEstimadosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "EVENTO", scope = RepEstimadosPOJO.class)
    public JAXBElement<String> createRepEstimadosPOJOEVENTO(String value) {
        return new JAXBElement<String>(_RepEstimadosPOJOEVENTO_QNAME, String.class, RepEstimadosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Double }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "PRECIOMERC", scope = RepEstimadosPOJO.class)
    public JAXBElement<Double> createRepEstimadosPOJOPRECIOMERC(Double value) {
        return new JAXBElement<Double>(_RepEstimadosPOJOPRECIOMERC_QNAME, Double.class, RepEstimadosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Long }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "TITULOS_AMORTIZAR", scope = RepEstimadosPOJO.class)
    public JAXBElement<Long> createRepEstimadosPOJOTITULOSAMORTIZAR(Long value) {
        return new JAXBElement<Long>(_RepEstimadosPOJOTITULOSAMORTIZAR_QNAME, Long.class, RepEstimadosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Double }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "TASAINTERES", scope = RepEstimadosPOJO.class)
    public JAXBElement<Double> createRepEstimadosPOJOTASAINTERES(Double value) {
        return new JAXBElement<Double>(_RepEstimadosPOJOTASAINTERES_QNAME, Double.class, RepEstimadosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Double }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "VALORNOMINAL", scope = RepEstimadosPOJO.class)
    public JAXBElement<Double> createRepEstimadosPOJOVALORNOMINAL(Double value) {
        return new JAXBElement<Double>(_RepEstimadosPOJOVALORNOMINAL_QNAME, Double.class, RepEstimadosPOJO.class, value);
    }

}
