
package com.pro.pap.mercados.service.ws.reporte.estimados.servicios.pojo;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Clase Java para RepEstimadosPOJO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="RepEstimadosPOJO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="CLIENTE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CUENTA" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="EMISORASERIE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ESTIMADOBRUTO" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="ESTIMADONETO" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="EVENTO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FACTOR_AMORT" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="FECHAPAGO" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="FINCUPON" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="IMPUESTO" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="IMPUESTO_MER_ORI" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="INICIOCUPON" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="ISIN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NOMBRECTA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NVOVALORNOM" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="PAGODIVISA" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="PLAZO" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="POSICION" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="PRECIOMERC" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="RAZONPAGO" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="TASAINTERES" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="TIPOCAMBIO" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="TIPOVALOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TITULOS_AMORTIZAR" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="UDI" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="VALORNOMINAL" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RepEstimadosPOJO", propOrder = {
    "cliente",
    "cuenta",
    "emisoraserie",
    "estimadobruto",
    "estimadoneto",
    "evento",
    "factoramort",
    "fechapago",
    "fincupon",
    "impuesto",
    "impuestomerori",
    "iniciocupon",
    "isin",
    "nombrecta",
    "nvovalornom",
    "pagodivisa",
    "plazo",
    "posicion",
    "preciomerc",
    "razonpago",
    "tasainteres",
    "tipocambio",
    "tipovalor",
    "titulosamortizar",
    "udi",
    "valornominal"
})
public class RepEstimadosPOJO {

    @XmlElementRef(name = "CLIENTE", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> cliente;
    @XmlElementRef(name = "CUENTA", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> cuenta;
    @XmlElementRef(name = "EMISORASERIE", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> emisoraserie;
    @XmlElementRef(name = "ESTIMADOBRUTO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> estimadobruto;
    @XmlElementRef(name = "ESTIMADONETO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> estimadoneto;
    @XmlElementRef(name = "EVENTO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> evento;
    @XmlElementRef(name = "FACTOR_AMORT", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> factoramort;
    @XmlElement(name = "FECHAPAGO")
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fechapago;
    @XmlElement(name = "FINCUPON")
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fincupon;
    @XmlElementRef(name = "IMPUESTO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> impuesto;
    @XmlElementRef(name = "IMPUESTO_MER_ORI", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> impuestomerori;
    @XmlElement(name = "INICIOCUPON")
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar iniciocupon;
    @XmlElementRef(name = "ISIN", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> isin;
    @XmlElementRef(name = "NOMBRECTA", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> nombrecta;
    @XmlElementRef(name = "NVOVALORNOM", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> nvovalornom;
    @XmlElementRef(name = "PAGODIVISA", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> pagodivisa;
    @XmlElementRef(name = "PLAZO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> plazo;
    @XmlElementRef(name = "POSICION", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Long> posicion;
    @XmlElementRef(name = "PRECIOMERC", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> preciomerc;
    @XmlElementRef(name = "RAZONPAGO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> razonpago;
    @XmlElementRef(name = "TASAINTERES", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> tasainteres;
    @XmlElementRef(name = "TIPOCAMBIO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> tipocambio;
    @XmlElementRef(name = "TIPOVALOR", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> tipovalor;
    @XmlElementRef(name = "TITULOS_AMORTIZAR", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Long> titulosamortizar;
    @XmlElementRef(name = "UDI", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> udi;
    @XmlElementRef(name = "VALORNOMINAL", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> valornominal;

    /**
     * Obtiene el valor de la propiedad cliente.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCLIENTE() {
        return cliente;
    }

    /**
     * Define el valor de la propiedad cliente.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCLIENTE(JAXBElement<String> value) {
        this.cliente = value;
    }

    /**
     * Obtiene el valor de la propiedad cuenta.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getCUENTA() {
        return cuenta;
    }

    /**
     * Define el valor de la propiedad cuenta.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setCUENTA(JAXBElement<Integer> value) {
        this.cuenta = value;
    }

    /**
     * Obtiene el valor de la propiedad emisoraserie.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getEMISORASERIE() {
        return emisoraserie;
    }

    /**
     * Define el valor de la propiedad emisoraserie.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setEMISORASERIE(JAXBElement<String> value) {
        this.emisoraserie = value;
    }

    /**
     * Obtiene el valor de la propiedad estimadobruto.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getESTIMADOBRUTO() {
        return estimadobruto;
    }

    /**
     * Define el valor de la propiedad estimadobruto.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setESTIMADOBRUTO(JAXBElement<Double> value) {
        this.estimadobruto = value;
    }

    /**
     * Obtiene el valor de la propiedad estimadoneto.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getESTIMADONETO() {
        return estimadoneto;
    }

    /**
     * Define el valor de la propiedad estimadoneto.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setESTIMADONETO(JAXBElement<Double> value) {
        this.estimadoneto = value;
    }

    /**
     * Obtiene el valor de la propiedad evento.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getEVENTO() {
        return evento;
    }

    /**
     * Define el valor de la propiedad evento.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setEVENTO(JAXBElement<String> value) {
        this.evento = value;
    }

    /**
     * Obtiene el valor de la propiedad factoramort.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getFACTORAMORT() {
        return factoramort;
    }

    /**
     * Define el valor de la propiedad factoramort.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setFACTORAMORT(JAXBElement<Double> value) {
        this.factoramort = value;
    }

    /**
     * Obtiene el valor de la propiedad fechapago.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFECHAPAGO() {
        return fechapago;
    }

    /**
     * Define el valor de la propiedad fechapago.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFECHAPAGO(XMLGregorianCalendar value) {
        this.fechapago = value;
    }

    /**
     * Obtiene el valor de la propiedad fincupon.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFINCUPON() {
        return fincupon;
    }

    /**
     * Define el valor de la propiedad fincupon.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFINCUPON(XMLGregorianCalendar value) {
        this.fincupon = value;
    }

    /**
     * Obtiene el valor de la propiedad impuesto.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getIMPUESTO() {
        return impuesto;
    }

    /**
     * Define el valor de la propiedad impuesto.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setIMPUESTO(JAXBElement<Double> value) {
        this.impuesto = value;
    }

    /**
     * Obtiene el valor de la propiedad impuestomerori.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getIMPUESTOMERORI() {
        return impuestomerori;
    }

    /**
     * Define el valor de la propiedad impuestomerori.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setIMPUESTOMERORI(JAXBElement<Double> value) {
        this.impuestomerori = value;
    }

    /**
     * Obtiene el valor de la propiedad iniciocupon.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getINICIOCUPON() {
        return iniciocupon;
    }

    /**
     * Define el valor de la propiedad iniciocupon.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setINICIOCUPON(XMLGregorianCalendar value) {
        this.iniciocupon = value;
    }

    /**
     * Obtiene el valor de la propiedad isin.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getISIN() {
        return isin;
    }

    /**
     * Define el valor de la propiedad isin.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setISIN(JAXBElement<String> value) {
        this.isin = value;
    }

    /**
     * Obtiene el valor de la propiedad nombrecta.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getNOMBRECTA() {
        return nombrecta;
    }

    /**
     * Define el valor de la propiedad nombrecta.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setNOMBRECTA(JAXBElement<String> value) {
        this.nombrecta = value;
    }

    /**
     * Obtiene el valor de la propiedad nvovalornom.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getNVOVALORNOM() {
        return nvovalornom;
    }

    /**
     * Define el valor de la propiedad nvovalornom.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setNVOVALORNOM(JAXBElement<Double> value) {
        this.nvovalornom = value;
    }

    /**
     * Obtiene el valor de la propiedad pagodivisa.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getPAGODIVISA() {
        return pagodivisa;
    }

    /**
     * Define el valor de la propiedad pagodivisa.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setPAGODIVISA(JAXBElement<Double> value) {
        this.pagodivisa = value;
    }

    /**
     * Obtiene el valor de la propiedad plazo.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getPLAZO() {
        return plazo;
    }

    /**
     * Define el valor de la propiedad plazo.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setPLAZO(JAXBElement<Integer> value) {
        this.plazo = value;
    }

    /**
     * Obtiene el valor de la propiedad posicion.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Long }{@code >}
     *     
     */
    public JAXBElement<Long> getPOSICION() {
        return posicion;
    }

    /**
     * Define el valor de la propiedad posicion.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Long }{@code >}
     *     
     */
    public void setPOSICION(JAXBElement<Long> value) {
        this.posicion = value;
    }

    /**
     * Obtiene el valor de la propiedad preciomerc.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getPRECIOMERC() {
        return preciomerc;
    }

    /**
     * Define el valor de la propiedad preciomerc.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setPRECIOMERC(JAXBElement<Double> value) {
        this.preciomerc = value;
    }

    /**
     * Obtiene el valor de la propiedad razonpago.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getRAZONPAGO() {
        return razonpago;
    }

    /**
     * Define el valor de la propiedad razonpago.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setRAZONPAGO(JAXBElement<Double> value) {
        this.razonpago = value;
    }

    /**
     * Obtiene el valor de la propiedad tasainteres.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getTASAINTERES() {
        return tasainteres;
    }

    /**
     * Define el valor de la propiedad tasainteres.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setTASAINTERES(JAXBElement<Double> value) {
        this.tasainteres = value;
    }

    /**
     * Obtiene el valor de la propiedad tipocambio.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getTIPOCAMBIO() {
        return tipocambio;
    }

    /**
     * Define el valor de la propiedad tipocambio.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setTIPOCAMBIO(JAXBElement<Double> value) {
        this.tipocambio = value;
    }

    /**
     * Obtiene el valor de la propiedad tipovalor.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getTIPOVALOR() {
        return tipovalor;
    }

    /**
     * Define el valor de la propiedad tipovalor.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTIPOVALOR(JAXBElement<String> value) {
        this.tipovalor = value;
    }

    /**
     * Obtiene el valor de la propiedad titulosamortizar.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Long }{@code >}
     *     
     */
    public JAXBElement<Long> getTITULOSAMORTIZAR() {
        return titulosamortizar;
    }

    /**
     * Define el valor de la propiedad titulosamortizar.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Long }{@code >}
     *     
     */
    public void setTITULOSAMORTIZAR(JAXBElement<Long> value) {
        this.titulosamortizar = value;
    }

    /**
     * Obtiene el valor de la propiedad udi.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getUDI() {
        return udi;
    }

    /**
     * Define el valor de la propiedad udi.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setUDI(JAXBElement<Double> value) {
        this.udi = value;
    }

    /**
     * Obtiene el valor de la propiedad valornominal.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getVALORNOMINAL() {
        return valornominal;
    }

    /**
     * Define el valor de la propiedad valornominal.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setVALORNOMINAL(JAXBElement<Double> value) {
        this.valornominal = value;
    }

}
