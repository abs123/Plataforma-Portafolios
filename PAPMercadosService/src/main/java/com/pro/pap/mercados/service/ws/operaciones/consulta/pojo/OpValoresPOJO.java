
package com.pro.pap.mercados.service.ws.operaciones.consulta.pojo;

import java.math.BigDecimal;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Clase Java para OpValoresPOJO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="OpValoresPOJO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="BENEFICIARIO_DE_CONTRAPARTE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CAJON_DESTINO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CAJON_ORIGEN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CLAVE_CONTRAPARTE" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="COMENTARIO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CONTRATO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CUPON" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="DTC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="EMISORA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ESTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FECHA_CONCERTACION" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="FECHA_DE_LIQUIDACION" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="FECHA_DE_RECEPCION" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="FOLIO_CONTROL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="HORA_ACTUALIZACION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="IMPORTE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         &lt;element name="ISIN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MEDIO_DE_LIQUIDACION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NOMBRE_DEL_CONTRATO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NOMBRE_DE_CONTRAPARTE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NUMFAIL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PLAZO" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="REFERENCIA_CLIENTE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="SERIE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ST_PARCIALIDAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TASA" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="TIPO_OPERACION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TIPO_VALOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TITULOS" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="TRN_ENVIADO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "OpValoresPOJO", propOrder = {
    "beneficiariodecontraparte",
    "cajondestino",
    "cajonorigen",
    "clavecontraparte",
    "comentario",
    "contrato",
    "cupon",
    "dtc",
    "emisora",
    "estatus",
    "fechaconcertacion",
    "fechadeliquidacion",
    "fechaderecepcion",
    "foliocontrol",
    "horaactualizacion",
    "importe",
    "isin",
    "mediodeliquidacion",
    "nombredelcontrato",
    "nombredecontraparte",
    "numfail",
    "plazo",
    "referenciacliente",
    "serie",
    "stparcialidad",
    "tasa",
    "tipooperacion",
    "tipovalor",
    "titulos",
    "trnenviado"
})
public class OpValoresPOJO {

    @XmlElementRef(name = "BENEFICIARIO_DE_CONTRAPARTE", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> beneficiariodecontraparte;
    @XmlElementRef(name = "CAJON_DESTINO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> cajondestino;
    @XmlElementRef(name = "CAJON_ORIGEN", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> cajonorigen;
    @XmlElementRef(name = "CLAVE_CONTRAPARTE", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> clavecontraparte;
    @XmlElementRef(name = "COMENTARIO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> comentario;
    @XmlElementRef(name = "CONTRATO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> contrato;
    @XmlElementRef(name = "CUPON", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> cupon;
    @XmlElementRef(name = "DTC", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> dtc;
    @XmlElementRef(name = "EMISORA", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> emisora;
    @XmlElementRef(name = "ESTATUS", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> estatus;
    @XmlElement(name = "FECHA_CONCERTACION")
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fechaconcertacion;
    @XmlElement(name = "FECHA_DE_LIQUIDACION")
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fechadeliquidacion;
    @XmlElement(name = "FECHA_DE_RECEPCION")
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fechaderecepcion;
    @XmlElementRef(name = "FOLIO_CONTROL", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> foliocontrol;
    @XmlElementRef(name = "HORA_ACTUALIZACION", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> horaactualizacion;
    @XmlElementRef(name = "IMPORTE", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> importe;
    @XmlElementRef(name = "ISIN", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> isin;
    @XmlElementRef(name = "MEDIO_DE_LIQUIDACION", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> mediodeliquidacion;
    @XmlElementRef(name = "NOMBRE_DEL_CONTRATO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> nombredelcontrato;
    @XmlElementRef(name = "NOMBRE_DE_CONTRAPARTE", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> nombredecontraparte;
    @XmlElementRef(name = "NUMFAIL", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> numfail;
    @XmlElementRef(name = "PLAZO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> plazo;
    @XmlElementRef(name = "REFERENCIA_CLIENTE", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> referenciacliente;
    @XmlElementRef(name = "SERIE", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> serie;
    @XmlElementRef(name = "ST_PARCIALIDAD", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> stparcialidad;
    @XmlElementRef(name = "TASA", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> tasa;
    @XmlElementRef(name = "TIPO_OPERACION", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> tipooperacion;
    @XmlElementRef(name = "TIPO_VALOR", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> tipovalor;
    @XmlElementRef(name = "TITULOS", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Long> titulos;
    @XmlElementRef(name = "TRN_ENVIADO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> trnenviado;

    /**
     * Obtiene el valor de la propiedad beneficiariodecontraparte.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getBENEFICIARIODECONTRAPARTE() {
        return beneficiariodecontraparte;
    }

    /**
     * Define el valor de la propiedad beneficiariodecontraparte.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setBENEFICIARIODECONTRAPARTE(JAXBElement<String> value) {
        this.beneficiariodecontraparte = value;
    }

    /**
     * Obtiene el valor de la propiedad cajondestino.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCAJONDESTINO() {
        return cajondestino;
    }

    /**
     * Define el valor de la propiedad cajondestino.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCAJONDESTINO(JAXBElement<String> value) {
        this.cajondestino = value;
    }

    /**
     * Obtiene el valor de la propiedad cajonorigen.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCAJONORIGEN() {
        return cajonorigen;
    }

    /**
     * Define el valor de la propiedad cajonorigen.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCAJONORIGEN(JAXBElement<String> value) {
        this.cajonorigen = value;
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
     * Obtiene el valor de la propiedad comentario.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCOMENTARIO() {
        return comentario;
    }

    /**
     * Define el valor de la propiedad comentario.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCOMENTARIO(JAXBElement<String> value) {
        this.comentario = value;
    }

    /**
     * Obtiene el valor de la propiedad contrato.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCONTRATO() {
        return contrato;
    }

    /**
     * Define el valor de la propiedad contrato.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCONTRATO(JAXBElement<String> value) {
        this.contrato = value;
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
     * Obtiene el valor de la propiedad dtc.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getDTC() {
        return dtc;
    }

    /**
     * Define el valor de la propiedad dtc.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setDTC(JAXBElement<String> value) {
        this.dtc = value;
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
     * Obtiene el valor de la propiedad estatus.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getESTATUS() {
        return estatus;
    }

    /**
     * Define el valor de la propiedad estatus.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setESTATUS(JAXBElement<String> value) {
        this.estatus = value;
    }

    /**
     * Obtiene el valor de la propiedad fechaconcertacion.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFECHACONCERTACION() {
        return fechaconcertacion;
    }

    /**
     * Define el valor de la propiedad fechaconcertacion.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFECHACONCERTACION(XMLGregorianCalendar value) {
        this.fechaconcertacion = value;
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
     * Obtiene el valor de la propiedad fechaderecepcion.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFECHADERECEPCION() {
        return fechaderecepcion;
    }

    /**
     * Define el valor de la propiedad fechaderecepcion.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFECHADERECEPCION(XMLGregorianCalendar value) {
        this.fechaderecepcion = value;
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
     * Obtiene el valor de la propiedad horaactualizacion.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getHORAACTUALIZACION() {
        return horaactualizacion;
    }

    /**
     * Define el valor de la propiedad horaactualizacion.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setHORAACTUALIZACION(JAXBElement<String> value) {
        this.horaactualizacion = value;
    }

    /**
     * Obtiene el valor de la propiedad importe.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getIMPORTE() {
        return importe;
    }

    /**
     * Define el valor de la propiedad importe.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setIMPORTE(JAXBElement<BigDecimal> value) {
        this.importe = value;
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
     * Obtiene el valor de la propiedad mediodeliquidacion.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMEDIODELIQUIDACION() {
        return mediodeliquidacion;
    }

    /**
     * Define el valor de la propiedad mediodeliquidacion.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMEDIODELIQUIDACION(JAXBElement<String> value) {
        this.mediodeliquidacion = value;
    }

    /**
     * Obtiene el valor de la propiedad nombredelcontrato.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getNOMBREDELCONTRATO() {
        return nombredelcontrato;
    }

    /**
     * Define el valor de la propiedad nombredelcontrato.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setNOMBREDELCONTRATO(JAXBElement<String> value) {
        this.nombredelcontrato = value;
    }

    /**
     * Obtiene el valor de la propiedad nombredecontraparte.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getNOMBREDECONTRAPARTE() {
        return nombredecontraparte;
    }

    /**
     * Define el valor de la propiedad nombredecontraparte.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setNOMBREDECONTRAPARTE(JAXBElement<String> value) {
        this.nombredecontraparte = value;
    }

    /**
     * Obtiene el valor de la propiedad numfail.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getNUMFAIL() {
        return numfail;
    }

    /**
     * Define el valor de la propiedad numfail.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setNUMFAIL(JAXBElement<String> value) {
        this.numfail = value;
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
     * Obtiene el valor de la propiedad referenciacliente.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getREFERENCIACLIENTE() {
        return referenciacliente;
    }

    /**
     * Define el valor de la propiedad referenciacliente.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setREFERENCIACLIENTE(JAXBElement<String> value) {
        this.referenciacliente = value;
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
     * Obtiene el valor de la propiedad stparcialidad.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getSTPARCIALIDAD() {
        return stparcialidad;
    }

    /**
     * Define el valor de la propiedad stparcialidad.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setSTPARCIALIDAD(JAXBElement<String> value) {
        this.stparcialidad = value;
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
     * Obtiene el valor de la propiedad tipooperacion.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getTIPOOPERACION() {
        return tipooperacion;
    }

    /**
     * Define el valor de la propiedad tipooperacion.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTIPOOPERACION(JAXBElement<String> value) {
        this.tipooperacion = value;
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
     * Obtiene el valor de la propiedad trnenviado.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getTRNENVIADO() {
        return trnenviado;
    }

    /**
     * Define el valor de la propiedad trnenviado.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTRNENVIADO(JAXBElement<String> value) {
        this.trnenviado = value;
    }

}
