
package com.pro.pap.mercados.service.ws.operaciones.alta;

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

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link CargaOperacionResponse }
     * 
     */
    public CargaOperacionResponse createCargaOperacionResponse() {
        return new CargaOperacionResponse();
    }

    /**
     * Create an instance of {@link EguardExcepcion }
     * 
     */
    public EguardExcepcion createEguardExcepcion() {
        return new EguardExcepcion();
    }

    /**
     * Create an instance of {@link CargaOperacion }
     * 
     */
    public CargaOperacion createCargaOperacion() {
        return new CargaOperacion();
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
