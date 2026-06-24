
package com.pro.pap.mercados.service.ws.cuentas;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.client package. 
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

    private final static QName _EguardExcepcion_QNAME = new QName("http://servicios", "EguardExcepcion");
    private final static QName _CtaEfectivoPOJONombre_QNAME = new QName("http://pojo.servicios", "nombre");
    private final static QName _CtaEfectivoPOJOCliente_QNAME = new QName("http://pojo.servicios", "cliente");
    private final static QName _CtaEfectivoPOJOLstChequeras_QNAME = new QName("http://pojo.servicios", "lstChequeras");
    private final static QName _CtaChequeraPOJOBeneficiario_QNAME = new QName("http://pojo.servicios", "beneficiario");
    private final static QName _CtaChequeraPOJONumCuentaChequera_QNAME = new QName("http://pojo.servicios", "numCuentaChequera");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ArrayOfCtaEfectivoPOJO }
     * 
     */
    public ArrayOfCtaEfectivoPOJO createArrayOfCtaEfectivoPOJO() {
        return new ArrayOfCtaEfectivoPOJO();
    }

    /**
     * Create an instance of {@link CtaEfectivoPOJO }
     * 
     */
    public CtaEfectivoPOJO createCtaEfectivoPOJO() {
        return new CtaEfectivoPOJO();
    }

    /**
     * Create an instance of {@link ArrayOfCtaChequeraPOJO }
     * 
     */
    public ArrayOfCtaChequeraPOJO createArrayOfCtaChequeraPOJO() {
        return new ArrayOfCtaChequeraPOJO();
    }

    /**
     * Create an instance of {@link CtaChequeraPOJO }
     * 
     */
    public CtaChequeraPOJO createCtaChequeraPOJO() {
        return new CtaChequeraPOJO();
    }

    /**
     * Create an instance of {@link GetCtasEfectivo }
     * 
     */
    public GetCtasEfectivo createGetCtasEfectivo() {
        return new GetCtasEfectivo();
    }

    /**
     * Create an instance of {@link EguardExcepcion }
     * 
     */
    public EguardExcepcion createEguardExcepcion() {
        return new EguardExcepcion();
    }

    /**
     * Create an instance of {@link GetCtasEfectivoResponse }
     * 
     */
    public GetCtasEfectivoResponse createGetCtasEfectivoResponse() {
        return new GetCtasEfectivoResponse();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link EguardExcepcion }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://servicios", name = "EguardExcepcion")
    public JAXBElement<EguardExcepcion> createEguardExcepcion(EguardExcepcion value) {
        return new JAXBElement<EguardExcepcion>(_EguardExcepcion_QNAME, EguardExcepcion.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "nombre", scope = CtaEfectivoPOJO.class)
    public JAXBElement<String> createCtaEfectivoPOJONombre(String value) {
        return new JAXBElement<String>(_CtaEfectivoPOJONombre_QNAME, String.class, CtaEfectivoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "cliente", scope = CtaEfectivoPOJO.class)
    public JAXBElement<String> createCtaEfectivoPOJOCliente(String value) {
        return new JAXBElement<String>(_CtaEfectivoPOJOCliente_QNAME, String.class, CtaEfectivoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ArrayOfCtaChequeraPOJO }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "lstChequeras", scope = CtaEfectivoPOJO.class)
    public JAXBElement<ArrayOfCtaChequeraPOJO> createCtaEfectivoPOJOLstChequeras(ArrayOfCtaChequeraPOJO value) {
        return new JAXBElement<ArrayOfCtaChequeraPOJO>(_CtaEfectivoPOJOLstChequeras_QNAME, ArrayOfCtaChequeraPOJO.class, CtaEfectivoPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "beneficiario", scope = CtaChequeraPOJO.class)
    public JAXBElement<String> createCtaChequeraPOJOBeneficiario(String value) {
        return new JAXBElement<String>(_CtaChequeraPOJOBeneficiario_QNAME, String.class, CtaChequeraPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "numCuentaChequera", scope = CtaChequeraPOJO.class)
    public JAXBElement<String> createCtaChequeraPOJONumCuentaChequera(String value) {
        return new JAXBElement<String>(_CtaChequeraPOJONumCuentaChequera_QNAME, String.class, CtaChequeraPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "cliente", scope = CtaChequeraPOJO.class)
    public JAXBElement<String> createCtaChequeraPOJOCliente(String value) {
        return new JAXBElement<String>(_CtaEfectivoPOJOCliente_QNAME, String.class, CtaChequeraPOJO.class, value);
    }

}
