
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
 * <p>Clase Java para OpEfectivoPOJO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="OpEfectivoPOJO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="BENEFICIARIO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CLAVE_CONTRAPARTE" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="COMENTARIO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CONTRAPARTE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CUENTA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CUENTA_DEPOSITO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ESTADO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FECHA_CONCERTACION" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="FECHA_LIQUIDACION" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="FECHA_RECEPCION" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="FOLIO_CONTROL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FOLIO_SIAC_SPEUA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="HORA_ACTUALIZACION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="IMPORTE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         &lt;element name="MEDIO_LIQUIDACION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="REFERENCIA_CLIENTE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TIPO_OPERACION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "OpEfectivoPOJO", propOrder = {
    "beneficiario",
    "clavecontraparte",
    "comentario",
    "contraparte",
    "cuenta",
    "cuentadeposito",
    "estado",
    "fechaconcertacion",
    "fechaliquidacion",
    "fecharecepcion",
    "foliocontrol",
    "foliosiacspeua",
    "horaactualizacion",
    "importe",
    "medioliquidacion",
    "referenciacliente",
    "tipooperacion"
})
public class OpEfectivoPOJO {

    @XmlElementRef(name = "BENEFICIARIO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> beneficiario;
    @XmlElementRef(name = "CLAVE_CONTRAPARTE", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> clavecontraparte;
    @XmlElementRef(name = "COMENTARIO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> comentario;
    @XmlElementRef(name = "CONTRAPARTE", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> contraparte;
    @XmlElementRef(name = "CUENTA", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> cuenta;
    @XmlElementRef(name = "CUENTA_DEPOSITO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> cuentadeposito;
    @XmlElementRef(name = "ESTADO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> estado;
    @XmlElement(name = "FECHA_CONCERTACION")
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fechaconcertacion;
    @XmlElement(name = "FECHA_LIQUIDACION")
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fechaliquidacion;
    @XmlElement(name = "FECHA_RECEPCION")
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fecharecepcion;
    @XmlElementRef(name = "FOLIO_CONTROL", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> foliocontrol;
    @XmlElementRef(name = "FOLIO_SIAC_SPEUA", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> foliosiacspeua;
    @XmlElementRef(name = "HORA_ACTUALIZACION", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> horaactualizacion;
    @XmlElementRef(name = "IMPORTE", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> importe;
    @XmlElementRef(name = "MEDIO_LIQUIDACION", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> medioliquidacion;
    @XmlElementRef(name = "REFERENCIA_CLIENTE", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> referenciacliente;
    @XmlElementRef(name = "TIPO_OPERACION", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> tipooperacion;

    /**
     * Obtiene el valor de la propiedad beneficiario.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getBENEFICIARIO() {
        return beneficiario;
    }

    /**
     * Define el valor de la propiedad beneficiario.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setBENEFICIARIO(JAXBElement<String> value) {
        this.beneficiario = value;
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
     * Obtiene el valor de la propiedad cuenta.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCUENTA() {
        return cuenta;
    }

    /**
     * Define el valor de la propiedad cuenta.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCUENTA(JAXBElement<String> value) {
        this.cuenta = value;
    }

    /**
     * Obtiene el valor de la propiedad cuentadeposito.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCUENTADEPOSITO() {
        return cuentadeposito;
    }

    /**
     * Define el valor de la propiedad cuentadeposito.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCUENTADEPOSITO(JAXBElement<String> value) {
        this.cuentadeposito = value;
    }

    /**
     * Obtiene el valor de la propiedad estado.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getESTADO() {
        return estado;
    }

    /**
     * Define el valor de la propiedad estado.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setESTADO(JAXBElement<String> value) {
        this.estado = value;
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
     * Obtiene el valor de la propiedad fechaliquidacion.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFECHALIQUIDACION() {
        return fechaliquidacion;
    }

    /**
     * Define el valor de la propiedad fechaliquidacion.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFECHALIQUIDACION(XMLGregorianCalendar value) {
        this.fechaliquidacion = value;
    }

    /**
     * Obtiene el valor de la propiedad fecharecepcion.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFECHARECEPCION() {
        return fecharecepcion;
    }

    /**
     * Define el valor de la propiedad fecharecepcion.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFECHARECEPCION(XMLGregorianCalendar value) {
        this.fecharecepcion = value;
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
     * Obtiene el valor de la propiedad foliosiacspeua.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getFOLIOSIACSPEUA() {
        return foliosiacspeua;
    }

    /**
     * Define el valor de la propiedad foliosiacspeua.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setFOLIOSIACSPEUA(JAXBElement<String> value) {
        this.foliosiacspeua = value;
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
     * Obtiene el valor de la propiedad medioliquidacion.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMEDIOLIQUIDACION() {
        return medioliquidacion;
    }

    /**
     * Define el valor de la propiedad medioliquidacion.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMEDIOLIQUIDACION(JAXBElement<String> value) {
        this.medioliquidacion = value;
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

}
