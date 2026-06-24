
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
 * <p>Clase Java para OpPosicionPOJO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="OpPosicionPOJO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="EMISORA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CONTRATO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FECHA_PRECIO" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="TIPO_TENENCIA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TITULOS" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="SERIE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="VALUACION_USD" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="PRECIO" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="ISIN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TIPO_VALOR_DESCRIPCION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CUPON" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="VALUACION_MXN" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="FECHA_AMORTIZACION" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="TIPO_VALOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NOMBRE_DEL_CONTRATO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "OpPosicionPOJO", propOrder = {
    "emisora",
    "contrato",
    "fechaprecio",
    "tipotenencia",
    "titulos",
    "serie",
    "valuacionusd",
    "precio",
    "isin",
    "tipovalordescripcion",
    "cupon",
    "valuacionmxn",
    "fechaamortizacion",
    "tipovalor",
    "nombredelcontrato"
})
public class OpPosicionPOJO {

    @XmlElementRef(name = "EMISORA", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> emisora;
    @XmlElementRef(name = "CONTRATO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> contrato;
    @XmlElement(name = "FECHA_PRECIO")
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fechaprecio;
    @XmlElementRef(name = "TIPO_TENENCIA", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> tipotenencia;
    @XmlElementRef(name = "TITULOS", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Long> titulos;
    @XmlElementRef(name = "SERIE", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> serie;
    @XmlElementRef(name = "VALUACION_USD", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> valuacionusd;
    @XmlElementRef(name = "PRECIO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> precio;
    @XmlElementRef(name = "ISIN", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> isin;
    @XmlElementRef(name = "TIPO_VALOR_DESCRIPCION", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> tipovalordescripcion;
    @XmlElementRef(name = "CUPON", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> cupon;
    @XmlElementRef(name = "VALUACION_MXN", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> valuacionmxn;
    @XmlElement(name = "FECHA_AMORTIZACION")
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fechaamortizacion;
    @XmlElementRef(name = "TIPO_VALOR", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> tipovalor;
    @XmlElementRef(name = "NOMBRE_DEL_CONTRATO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> nombredelcontrato;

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
     * Obtiene el valor de la propiedad fechaprecio.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFECHAPRECIO() {
        return fechaprecio;
    }

    /**
     * Define el valor de la propiedad fechaprecio.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFECHAPRECIO(XMLGregorianCalendar value) {
        this.fechaprecio = value;
    }

    /**
     * Obtiene el valor de la propiedad tipotenencia.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getTIPOTENENCIA() {
        return tipotenencia;
    }

    /**
     * Define el valor de la propiedad tipotenencia.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTIPOTENENCIA(JAXBElement<String> value) {
        this.tipotenencia = value;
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
     * Obtiene el valor de la propiedad valuacionusd.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getVALUACIONUSD() {
        return valuacionusd;
    }

    /**
     * Define el valor de la propiedad valuacionusd.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setVALUACIONUSD(JAXBElement<Double> value) {
        this.valuacionusd = value;
    }

    /**
     * Obtiene el valor de la propiedad precio.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getPRECIO() {
        return precio;
    }

    /**
     * Define el valor de la propiedad precio.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setPRECIO(JAXBElement<Double> value) {
        this.precio = value;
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
     * Obtiene el valor de la propiedad tipovalordescripcion.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getTIPOVALORDESCRIPCION() {
        return tipovalordescripcion;
    }

    /**
     * Define el valor de la propiedad tipovalordescripcion.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTIPOVALORDESCRIPCION(JAXBElement<String> value) {
        this.tipovalordescripcion = value;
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
     * Obtiene el valor de la propiedad valuacionmxn.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getVALUACIONMXN() {
        return valuacionmxn;
    }

    /**
     * Define el valor de la propiedad valuacionmxn.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setVALUACIONMXN(JAXBElement<Double> value) {
        this.valuacionmxn = value;
    }

    /**
     * Obtiene el valor de la propiedad fechaamortizacion.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFECHAAMORTIZACION() {
        return fechaamortizacion;
    }

    /**
     * Define el valor de la propiedad fechaamortizacion.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFECHAAMORTIZACION(XMLGregorianCalendar value) {
        this.fechaamortizacion = value;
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

}
