
package com.pro.pap.mercados.service.ws.operaciones.detalle;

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

    private final static QName _CargosPOJOSERIE_QNAME = new QName("http://pojo.servicios", "SERIE");
    private final static QName _CargosPOJOCONTRAPARTE_QNAME = new QName("http://pojo.servicios", "CONTRAPARTE");
    private final static QName _CargosPOJOOPERACION_QNAME = new QName("http://pojo.servicios", "OPERACION");
    private final static QName _CargosPOJOEMISORA_QNAME = new QName("http://pojo.servicios", "EMISORA");
    private final static QName _EventosCargosPOJODESCRIPCION_QNAME = new QName("http://pojo.servicios", "DESCRIPCION");
    private final static QName _EventosCargosPOJOCONTRATO_QNAME = new QName("http://pojo.servicios", "CONTRATO");
    private final static QName _EventosCargosPOJOTIPOVALOR_QNAME = new QName("http://pojo.servicios", "TIPO_VALOR");
    private final static QName _DetallePrecontablePOJOABONOSEVENTO_QNAME = new QName("http://pojo.servicios", "ABONOSEVENTO");
    private final static QName _DetallePrecontablePOJOCARGOS_QNAME = new QName("http://pojo.servicios", "CARGOS");
    private final static QName _DetallePrecontablePOJOCARGOSEVENTO_QNAME = new QName("http://pojo.servicios", "CARGOSEVENTO");
    private final static QName _DetallePrecontablePOJOABONOS_QNAME = new QName("http://pojo.servicios", "ABONOS");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: servicios.pojo
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link DetallePrecontablePOJO }
     * 
     */
    public DetallePrecontablePOJO createDetallePrecontablePOJO() {
        return new DetallePrecontablePOJO();
    }

    /**
     * Create an instance of {@link AbonosPOJO }
     * 
     */
    public AbonosPOJO createAbonosPOJO() {
        return new AbonosPOJO();
    }

    /**
     * Create an instance of {@link EventosAbonosPOJO }
     * 
     */
    public EventosAbonosPOJO createEventosAbonosPOJO() {
        return new EventosAbonosPOJO();
    }

    /**
     * Create an instance of {@link ArrayOfEventosAbonosPOJO }
     * 
     */
    public ArrayOfEventosAbonosPOJO createArrayOfEventosAbonosPOJO() {
        return new ArrayOfEventosAbonosPOJO();
    }

    /**
     * Create an instance of {@link ArrayOfAbonosPOJO }
     * 
     */
    public ArrayOfAbonosPOJO createArrayOfAbonosPOJO() {
        return new ArrayOfAbonosPOJO();
    }

    /**
     * Create an instance of {@link CargosPOJO }
     * 
     */
    public CargosPOJO createCargosPOJO() {
        return new CargosPOJO();
    }

    /**
     * Create an instance of {@link ArrayOfCargosPOJO }
     * 
     */
    public ArrayOfCargosPOJO createArrayOfCargosPOJO() {
        return new ArrayOfCargosPOJO();
    }

    /**
     * Create an instance of {@link ArrayOfEventosCargosPOJO }
     * 
     */
    public ArrayOfEventosCargosPOJO createArrayOfEventosCargosPOJO() {
        return new ArrayOfEventosCargosPOJO();
    }

    /**
     * Create an instance of {@link EventosCargosPOJO }
     * 
     */
    public EventosCargosPOJO createEventosCargosPOJO() {
        return new EventosCargosPOJO();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "SERIE", scope = CargosPOJO.class)
    public JAXBElement<String> createCargosPOJOSERIE(String value) {
        return new JAXBElement<String>(_CargosPOJOSERIE_QNAME, String.class, CargosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "CONTRAPARTE", scope = CargosPOJO.class)
    public JAXBElement<String> createCargosPOJOCONTRAPARTE(String value) {
        return new JAXBElement<String>(_CargosPOJOCONTRAPARTE_QNAME, String.class, CargosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "OPERACION", scope = CargosPOJO.class)
    public JAXBElement<String> createCargosPOJOOPERACION(String value) {
        return new JAXBElement<String>(_CargosPOJOOPERACION_QNAME, String.class, CargosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "EMISORA", scope = CargosPOJO.class)
    public JAXBElement<String> createCargosPOJOEMISORA(String value) {
        return new JAXBElement<String>(_CargosPOJOEMISORA_QNAME, String.class, CargosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "DESCRIPCION", scope = EventosCargosPOJO.class)
    public JAXBElement<String> createEventosCargosPOJODESCRIPCION(String value) {
        return new JAXBElement<String>(_EventosCargosPOJODESCRIPCION_QNAME, String.class, EventosCargosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "SERIE", scope = EventosCargosPOJO.class)
    public JAXBElement<String> createEventosCargosPOJOSERIE(String value) {
        return new JAXBElement<String>(_CargosPOJOSERIE_QNAME, String.class, EventosCargosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "EMISORA", scope = EventosCargosPOJO.class)
    public JAXBElement<String> createEventosCargosPOJOEMISORA(String value) {
        return new JAXBElement<String>(_CargosPOJOEMISORA_QNAME, String.class, EventosCargosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "CONTRATO", scope = EventosCargosPOJO.class)
    public JAXBElement<String> createEventosCargosPOJOCONTRATO(String value) {
        return new JAXBElement<String>(_EventosCargosPOJOCONTRATO_QNAME, String.class, EventosCargosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "TIPO_VALOR", scope = EventosCargosPOJO.class)
    public JAXBElement<String> createEventosCargosPOJOTIPOVALOR(String value) {
        return new JAXBElement<String>(_EventosCargosPOJOTIPOVALOR_QNAME, String.class, EventosCargosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "DESCRIPCION", scope = EventosAbonosPOJO.class)
    public JAXBElement<String> createEventosAbonosPOJODESCRIPCION(String value) {
        return new JAXBElement<String>(_EventosCargosPOJODESCRIPCION_QNAME, String.class, EventosAbonosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "SERIE", scope = EventosAbonosPOJO.class)
    public JAXBElement<String> createEventosAbonosPOJOSERIE(String value) {
        return new JAXBElement<String>(_CargosPOJOSERIE_QNAME, String.class, EventosAbonosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "EMISORA", scope = EventosAbonosPOJO.class)
    public JAXBElement<String> createEventosAbonosPOJOEMISORA(String value) {
        return new JAXBElement<String>(_CargosPOJOEMISORA_QNAME, String.class, EventosAbonosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "CONTRATO", scope = EventosAbonosPOJO.class)
    public JAXBElement<String> createEventosAbonosPOJOCONTRATO(String value) {
        return new JAXBElement<String>(_EventosCargosPOJOCONTRATO_QNAME, String.class, EventosAbonosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "TIPO_VALOR", scope = EventosAbonosPOJO.class)
    public JAXBElement<String> createEventosAbonosPOJOTIPOVALOR(String value) {
        return new JAXBElement<String>(_EventosCargosPOJOTIPOVALOR_QNAME, String.class, EventosAbonosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ArrayOfEventosAbonosPOJO }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "ABONOSEVENTO", scope = DetallePrecontablePOJO.class)
    public JAXBElement<ArrayOfEventosAbonosPOJO> createDetallePrecontablePOJOABONOSEVENTO(ArrayOfEventosAbonosPOJO value) {
        return new JAXBElement<ArrayOfEventosAbonosPOJO>(_DetallePrecontablePOJOABONOSEVENTO_QNAME, ArrayOfEventosAbonosPOJO.class, DetallePrecontablePOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ArrayOfCargosPOJO }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "CARGOS", scope = DetallePrecontablePOJO.class)
    public JAXBElement<ArrayOfCargosPOJO> createDetallePrecontablePOJOCARGOS(ArrayOfCargosPOJO value) {
        return new JAXBElement<ArrayOfCargosPOJO>(_DetallePrecontablePOJOCARGOS_QNAME, ArrayOfCargosPOJO.class, DetallePrecontablePOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ArrayOfEventosCargosPOJO }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "CARGOSEVENTO", scope = DetallePrecontablePOJO.class)
    public JAXBElement<ArrayOfEventosCargosPOJO> createDetallePrecontablePOJOCARGOSEVENTO(ArrayOfEventosCargosPOJO value) {
        return new JAXBElement<ArrayOfEventosCargosPOJO>(_DetallePrecontablePOJOCARGOSEVENTO_QNAME, ArrayOfEventosCargosPOJO.class, DetallePrecontablePOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ArrayOfAbonosPOJO }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "ABONOS", scope = DetallePrecontablePOJO.class)
    public JAXBElement<ArrayOfAbonosPOJO> createDetallePrecontablePOJOABONOS(ArrayOfAbonosPOJO value) {
        return new JAXBElement<ArrayOfAbonosPOJO>(_DetallePrecontablePOJOABONOS_QNAME, ArrayOfAbonosPOJO.class, DetallePrecontablePOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "SERIE", scope = AbonosPOJO.class)
    public JAXBElement<String> createAbonosPOJOSERIE(String value) {
        return new JAXBElement<String>(_CargosPOJOSERIE_QNAME, String.class, AbonosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "CONTRAPARTE", scope = AbonosPOJO.class)
    public JAXBElement<String> createAbonosPOJOCONTRAPARTE(String value) {
        return new JAXBElement<String>(_CargosPOJOCONTRAPARTE_QNAME, String.class, AbonosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "OPERACION", scope = AbonosPOJO.class)
    public JAXBElement<String> createAbonosPOJOOPERACION(String value) {
        return new JAXBElement<String>(_CargosPOJOOPERACION_QNAME, String.class, AbonosPOJO.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://pojo.servicios", name = "EMISORA", scope = AbonosPOJO.class)
    public JAXBElement<String> createAbonosPOJOEMISORA(String value) {
        return new JAXBElement<String>(_CargosPOJOEMISORA_QNAME, String.class, AbonosPOJO.class, value);
    }

}
