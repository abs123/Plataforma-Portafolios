
package com.pro.pap.mercados.service.ws.reporte.indeval.servicios.pojo;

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

    private final static QName _RepIndevalPOJOBOVEDA_QNAME = new QName("http://pojo.servicios", "BOVEDA");
    private final static QName _RepIndevalPOJOCUENTA_QNAME = new QName("http://pojo.servicios", "CUENTA");
    private final static QName _RepIndevalPOJOPOSICION_QNAME = new QName("http://pojo.servicios", "POSICION");
    private final static QName _RepIndevalPOJOISIN_QNAME = new QName("http://pojo.servicios", "ISIN");
    private final static QName _RepIndevalPOJOVALORNOMINAL_QNAME = new QName("http://pojo.servicios", "VALOR_NOMINAL");
    private final static QName _RepIndevalPOJOSERIE_QNAME = new QName("http://pojo.servicios", "SERIE");
    private final static QName _RepIndevalPOJOVALUACION_QNAME = new QName("http://pojo.servicios", "VALUACION");
    private final static QName _RepIndevalPOJONODISPONIBLE_QNAME = new QName("http://pojo.servicios", "NO_DISPONIBLE");
    private final static QName _RepIndevalPOJOEMISORA_QNAME = new QName("http://pojo.servicios", "EMISORA");
    private final static QName _RepIndevalPOJOCUPON_QNAME = new QName("http://pojo.servicios", "CUPON");
    private final static QName _RepIndevalPOJOTIPOVALOR_QNAME = new QName("http://pojo.servicios", "TIPO_VALOR");
    private final static QName _RepIndevalPOJODISPONIBLE_QNAME = new QName("http://pojo.servicios", "DISPONIBLE");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: servicios.pojo
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ArrayOfRepIndevalPOJO }
     * 
     */
    public ArrayOfRepIndevalPOJO createArrayOfRepIndevalPOJO() {
        return new ArrayOfRepIndevalPOJO();
    }

    /**
     * Create an instance of {@link RepIndevalPOJO }
     * 
     */
    public RepIndevalPOJO createRepIndevalPOJO() {
        return new RepIndevalPOJO();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "BOVEDA", scope = RepIndevalPOJO.class)
    public JAXBElement<String> createRepIndevalPOJOBOVEDA(String value) {
        return new JAXBElement<String>(_RepIndevalPOJOBOVEDA_QNAME, String.class, RepIndevalPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "CUENTA", scope = RepIndevalPOJO.class)
    public JAXBElement<String> createRepIndevalPOJOCUENTA(String value) {
        return new JAXBElement<String>(_RepIndevalPOJOCUENTA_QNAME, String.class, RepIndevalPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Long }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "POSICION", scope = RepIndevalPOJO.class)
    public JAXBElement<Long> createRepIndevalPOJOPOSICION(Long value) {
        return new JAXBElement<Long>(_RepIndevalPOJOPOSICION_QNAME, Long.class, RepIndevalPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "ISIN", scope = RepIndevalPOJO.class)
    public JAXBElement<String> createRepIndevalPOJOISIN(String value) {
        return new JAXBElement<String>(_RepIndevalPOJOISIN_QNAME, String.class, RepIndevalPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Double }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "VALOR_NOMINAL", scope = RepIndevalPOJO.class)
    public JAXBElement<Double> createRepIndevalPOJOVALORNOMINAL(Double value) {
        return new JAXBElement<Double>(_RepIndevalPOJOVALORNOMINAL_QNAME, Double.class, RepIndevalPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "SERIE", scope = RepIndevalPOJO.class)
    public JAXBElement<String> createRepIndevalPOJOSERIE(String value) {
        return new JAXBElement<String>(_RepIndevalPOJOSERIE_QNAME, String.class, RepIndevalPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Double }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "VALUACION", scope = RepIndevalPOJO.class)
    public JAXBElement<Double> createRepIndevalPOJOVALUACION(Double value) {
        return new JAXBElement<Double>(_RepIndevalPOJOVALUACION_QNAME, Double.class, RepIndevalPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Long }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "NO_DISPONIBLE", scope = RepIndevalPOJO.class)
    public JAXBElement<Long> createRepIndevalPOJONODISPONIBLE(Long value) {
        return new JAXBElement<Long>(_RepIndevalPOJONODISPONIBLE_QNAME, Long.class, RepIndevalPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "EMISORA", scope = RepIndevalPOJO.class)
    public JAXBElement<String> createRepIndevalPOJOEMISORA(String value) {
        return new JAXBElement<String>(_RepIndevalPOJOEMISORA_QNAME, String.class, RepIndevalPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "CUPON", scope = RepIndevalPOJO.class)
    public JAXBElement<Integer> createRepIndevalPOJOCUPON(Integer value) {
        return new JAXBElement<Integer>(_RepIndevalPOJOCUPON_QNAME, Integer.class, RepIndevalPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "TIPO_VALOR", scope = RepIndevalPOJO.class)
    public JAXBElement<String> createRepIndevalPOJOTIPOVALOR(String value) {
        return new JAXBElement<String>(_RepIndevalPOJOTIPOVALOR_QNAME, String.class, RepIndevalPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Long }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "DISPONIBLE", scope = RepIndevalPOJO.class)
    public JAXBElement<Long> createRepIndevalPOJODISPONIBLE(Long value) {
        return new JAXBElement<Long>(_RepIndevalPOJODISPONIBLE_QNAME, Long.class, RepIndevalPOJO.class, value);
    }

}
