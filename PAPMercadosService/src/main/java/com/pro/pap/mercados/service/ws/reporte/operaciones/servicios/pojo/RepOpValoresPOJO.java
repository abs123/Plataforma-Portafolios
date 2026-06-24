
package com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Clase Java para RepOpValoresPOJO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="RepOpValoresPOJO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="PLAZO" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="EMISORA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FECHA_DE_LIQUIDACION" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="IMPORTE" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="SERIE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ISIN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FECHA_DE_VENCIMIENTO" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="CONTRAPARTE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CLAVE_CONTRAPARTE" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="CUPON" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="DESC_OPERACION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TASA" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="TIPO_VALOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="USUARIO_AUTORIZA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FOLIO_INDEVAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CONTRATO" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="NOMBRE_FISCAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FECHA_AUTORIZA" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="USUARIO_CAPTURA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TITULOS" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="REFERENCIA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DESC_OPERACION_ING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FOLIO_CONTROL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FECHA_CAPTURA" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="INDICADOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PRECIO_TITULO" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RepOpValoresPOJO", propOrder = {
    "plazo",
    "emisora",
    "fechadeliquidacion",
    "importe",
    "serie",
    "isin",
    "fechadevencimiento",
    "contraparte",
    "clavecontraparte",
    "cupon",
    "descoperacion",
    "tasa",
    "tipovalor",
    "usuarioautoriza",
    "folioindeval",
    "contrato",
    "nombrefiscal",
    "fechaautoriza",
    "usuariocaptura",
    "titulos",
    "referencia",
    "descoperacioning",
    "foliocontrol",
    "fechacaptura",
    "indicador",
    "preciotitulo"
})
public class RepOpValoresPOJO {

    @XmlElementRef(name = "PLAZO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> plazo;
    @XmlElementRef(name = "EMISORA", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> emisora;
    @XmlElement(name = "FECHA_DE_LIQUIDACION")
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fechadeliquidacion;
    @XmlElementRef(name = "IMPORTE", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> importe;
    @XmlElementRef(name = "SERIE", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> serie;
    @XmlElementRef(name = "ISIN", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> isin;
    @XmlElement(name = "FECHA_DE_VENCIMIENTO")
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fechadevencimiento;
    @XmlElementRef(name = "CONTRAPARTE", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> contraparte;
    @XmlElementRef(name = "CLAVE_CONTRAPARTE", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> clavecontraparte;
    @XmlElementRef(name = "CUPON", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> cupon;
    @XmlElementRef(name = "DESC_OPERACION", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> descoperacion;
    @XmlElementRef(name = "TASA", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> tasa;
    @XmlElementRef(name = "TIPO_VALOR", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> tipovalor;
    @XmlElementRef(name = "USUARIO_AUTORIZA", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> usuarioautoriza;
    @XmlElementRef(name = "FOLIO_INDEVAL", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> folioindeval;
    @XmlElementRef(name = "CONTRATO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> contrato;
    @XmlElementRef(name = "NOMBRE_FISCAL", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> nombrefiscal;
    @XmlElement(name = "FECHA_AUTORIZA")
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fechaautoriza;
    @XmlElementRef(name = "USUARIO_CAPTURA", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> usuariocaptura;
    @XmlElementRef(name = "TITULOS", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Long> titulos;
    @XmlElementRef(name = "REFERENCIA", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> referencia;
    @XmlElementRef(name = "DESC_OPERACION_ING", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> descoperacioning;
    @XmlElementRef(name = "FOLIO_CONTROL", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> foliocontrol;
    @XmlElement(name = "FECHA_CAPTURA")
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fechacaptura;
    @XmlElementRef(name = "INDICADOR", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> indicador;
    @XmlElementRef(name = "PRECIO_TITULO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> preciotitulo;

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
     * Obtiene el valor de la propiedad emisora.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getEMISORA() {
        return emisora;
    }

    /**
     * Define el valor de la propiedad emisora.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setEMISORA(JAXBElement<String> value) {
        this.emisora = value;
    }

    /**
     * Obtiene el valor de la propiedad fechadeliquidacion.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFECHADELIQUIDACION() {
        return fechadeliquidacion;
    }

    /**
     * Define el valor de la propiedad fechadeliquidacion.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFECHADELIQUIDACION(XMLGregorianCalendar value) {
        this.fechadeliquidacion = value;
    }

    /**
     * Obtiene el valor de la propiedad importe.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getIMPORTE() {
        return importe;
    }

    /**
     * Define el valor de la propiedad importe.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setIMPORTE(JAXBElement<Double> value) {
        this.importe = value;
    }

    /**
     * Obtiene el valor de la propiedad serie.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getSERIE() {
        return serie;
    }

    /**
     * Define el valor de la propiedad serie.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setSERIE(JAXBElement<String> value) {
        this.serie = value;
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
     * Obtiene el valor de la propiedad fechadevencimiento.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFECHADEVENCIMIENTO() {
        return fechadevencimiento;
    }

    /**
     * Define el valor de la propiedad fechadevencimiento.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFECHADEVENCIMIENTO(XMLGregorianCalendar value) {
        this.fechadevencimiento = value;
    }

    /**
     * Obtiene el valor de la propiedad contraparte.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCONTRAPARTE() {
        return contraparte;
    }

    /**
     * Define el valor de la propiedad contraparte.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCONTRAPARTE(JAXBElement<String> value) {
        this.contraparte = value;
    }

    /**
     * Obtiene el valor de la propiedad clavecontraparte.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getCLAVECONTRAPARTE() {
        return clavecontraparte;
    }

    /**
     * Define el valor de la propiedad clavecontraparte.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setCLAVECONTRAPARTE(JAXBElement<Integer> value) {
        this.clavecontraparte = value;
    }

    /**
     * Obtiene el valor de la propiedad cupon.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getCUPON() {
        return cupon;
    }

    /**
     * Define el valor de la propiedad cupon.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setCUPON(JAXBElement<Integer> value) {
        this.cupon = value;
    }

    /**
     * Obtiene el valor de la propiedad descoperacion.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getDESCOPERACION() {
        return descoperacion;
    }

    /**
     * Define el valor de la propiedad descoperacion.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setDESCOPERACION(JAXBElement<String> value) {
        this.descoperacion = value;
    }

    /**
     * Obtiene el valor de la propiedad tasa.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getTASA() {
        return tasa;
    }

    /**
     * Define el valor de la propiedad tasa.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setTASA(JAXBElement<Double> value) {
        this.tasa = value;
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
     * Obtiene el valor de la propiedad usuarioautoriza.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getUSUARIOAUTORIZA() {
        return usuarioautoriza;
    }

    /**
     * Define el valor de la propiedad usuarioautoriza.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setUSUARIOAUTORIZA(JAXBElement<String> value) {
        this.usuarioautoriza = value;
    }

    /**
     * Obtiene el valor de la propiedad folioindeval.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getFOLIOINDEVAL() {
        return folioindeval;
    }

    /**
     * Define el valor de la propiedad folioindeval.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setFOLIOINDEVAL(JAXBElement<String> value) {
        this.folioindeval = value;
    }

    /**
     * Obtiene el valor de la propiedad contrato.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getCONTRATO() {
        return contrato;
    }

    /**
     * Define el valor de la propiedad contrato.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setCONTRATO(JAXBElement<Integer> value) {
        this.contrato = value;
    }

    /**
     * Obtiene el valor de la propiedad nombrefiscal.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getNOMBREFISCAL() {
        return nombrefiscal;
    }

    /**
     * Define el valor de la propiedad nombrefiscal.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setNOMBREFISCAL(JAXBElement<String> value) {
        this.nombrefiscal = value;
    }

    /**
     * Obtiene el valor de la propiedad fechaautoriza.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFECHAAUTORIZA() {
        return fechaautoriza;
    }

    /**
     * Define el valor de la propiedad fechaautoriza.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFECHAAUTORIZA(XMLGregorianCalendar value) {
        this.fechaautoriza = value;
    }

    /**
     * Obtiene el valor de la propiedad usuariocaptura.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getUSUARIOCAPTURA() {
        return usuariocaptura;
    }

    /**
     * Define el valor de la propiedad usuariocaptura.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setUSUARIOCAPTURA(JAXBElement<String> value) {
        this.usuariocaptura = value;
    }

    /**
     * Obtiene el valor de la propiedad titulos.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Long }{@code >}
     *     
     */
    public JAXBElement<Long> getTITULOS() {
        return titulos;
    }

    /**
     * Define el valor de la propiedad titulos.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Long }{@code >}
     *     
     */
    public void setTITULOS(JAXBElement<Long> value) {
        this.titulos = value;
    }

    /**
     * Obtiene el valor de la propiedad referencia.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getREFERENCIA() {
        return referencia;
    }

    /**
     * Define el valor de la propiedad referencia.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setREFERENCIA(JAXBElement<String> value) {
        this.referencia = value;
    }

    /**
     * Obtiene el valor de la propiedad descoperacioning.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getDESCOPERACIONING() {
        return descoperacioning;
    }

    /**
     * Define el valor de la propiedad descoperacioning.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setDESCOPERACIONING(JAXBElement<String> value) {
        this.descoperacioning = value;
    }

    /**
     * Obtiene el valor de la propiedad foliocontrol.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getFOLIOCONTROL() {
        return foliocontrol;
    }

    /**
     * Define el valor de la propiedad foliocontrol.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setFOLIOCONTROL(JAXBElement<String> value) {
        this.foliocontrol = value;
    }

    /**
     * Obtiene el valor de la propiedad fechacaptura.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFECHACAPTURA() {
        return fechacaptura;
    }

    /**
     * Define el valor de la propiedad fechacaptura.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFECHACAPTURA(XMLGregorianCalendar value) {
        this.fechacaptura = value;
    }

    /**
     * Obtiene el valor de la propiedad indicador.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getINDICADOR() {
        return indicador;
    }

    /**
     * Define el valor de la propiedad indicador.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setINDICADOR(JAXBElement<String> value) {
        this.indicador = value;
    }

    /**
     * Obtiene el valor de la propiedad preciotitulo.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getPRECIOTITULO() {
        return preciotitulo;
    }

    /**
     * Define el valor de la propiedad preciotitulo.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setPRECIOTITULO(JAXBElement<Double> value) {
        this.preciotitulo = value;
    }

}
