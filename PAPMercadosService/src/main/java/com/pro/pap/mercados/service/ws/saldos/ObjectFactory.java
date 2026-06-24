
package com.pro.pap.mercados.service.ws.saldos;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the servicios package. 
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

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: servicios
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ConsultarSaldos }
     * 
     */
    public ConsultarSaldos createConsultarSaldos() {
        return new ConsultarSaldos();
    }

    /**
     * Create an instance of {@link EguardExcepcion }
     * 
     */
    public EguardExcepcion createEguardExcepcion() {
        return new EguardExcepcion();
    }

    /**
     * Create an instance of {@link ConsultarSaldosFechaResponse }
     * 
     */
    public ConsultarSaldosFechaResponse createConsultarSaldosFechaResponse() {
        return new ConsultarSaldosFechaResponse();
    }

    /**
     * Create an instance of {@link ArrayOfDouble }
     * 
     */
    public ArrayOfDouble createArrayOfDouble() {
        return new ArrayOfDouble();
    }

    /**
     * Create an instance of {@link ConsultarSaldosResponse }
     * 
     */
    public ConsultarSaldosResponse createConsultarSaldosResponse() {
        return new ConsultarSaldosResponse();
    }

    /**
     * Create an instance of {@link ConsultarSaldosFecha }
     * 
     */
    public ConsultarSaldosFecha createConsultarSaldosFecha() {
        return new ConsultarSaldosFecha();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link EguardExcepcion }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://servicios", name = "EguardExcepcion")
    public JAXBElement<EguardExcepcion> createEguardExcepcion(EguardExcepcion value) {
        return new JAXBElement<EguardExcepcion>(_EguardExcepcion_QNAME, EguardExcepcion.class, null, value);
    }

}
