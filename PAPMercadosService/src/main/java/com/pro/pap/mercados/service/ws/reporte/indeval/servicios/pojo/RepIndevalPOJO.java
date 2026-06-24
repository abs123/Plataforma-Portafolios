
package com.pro.pap.mercados.service.ws.reporte.indeval.servicios.pojo;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Clase Java para RepIndevalPOJO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="RepIndevalPOJO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="BOVEDA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CUENTA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CUPON" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="DISPONIBLE" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="EMISORA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FECHA_REPORTE" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="ISIN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NO_DISPONIBLE" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="POSICION" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="SERIE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TIPO_VALOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="VALOR_NOMINAL" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="VALUACION" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RepIndevalPOJO", propOrder = {
    "boveda",
    "cuenta",
    "cupon",
    "disponible",
    "emisora",
    "fechareporte",
    "isin",
    "nodisponible",
    "posicion",
    "serie",
    "tipovalor",
    "valornominal",
    "valuacion"
})
public class RepIndevalPOJO {

    @XmlElementRef(name = "BOVEDA", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> boveda;
    @XmlElementRef(name = "CUENTA", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> cuenta;
    @XmlElementRef(name = "CUPON", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> cupon;
    @XmlElementRef(name = "DISPONIBLE", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Long> disponible;
    @XmlElementRef(name = "EMISORA", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> emisora;
    @XmlElement(name = "FECHA_REPORTE")
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fechareporte;
    @XmlElementRef(name = "ISIN", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> isin;
    @XmlElementRef(name = "NO_DISPONIBLE", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Long> nodisponible;
    @XmlElementRef(name = "POSICION", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Long> posicion;
    @XmlElementRef(name = "SERIE", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> serie;
    @XmlElementRef(name = "TIPO_VALOR", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> tipovalor;
    @XmlElementRef(name = "VALOR_NOMINAL", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> valornominal;
    @XmlElementRef(name = "VALUACION", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> valuacion;

    /**
     * Obtiene el valor de la propiedad boveda.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getBOVEDA() {
        return boveda;
    }

    /**
     * Define el valor de la propiedad boveda.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setBOVEDA(JAXBElement<String> value) {
        this.boveda = value;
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
     * Obtiene el valor de la propiedad disponible.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Long }{@code >}
     *     
     */
    public JAXBElement<Long> getDISPONIBLE() {
        return disponible;
    }

    /**
     * Define el valor de la propiedad disponible.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Long }{@code >}
     *     
     */
    public void setDISPONIBLE(JAXBElement<Long> value) {
        this.disponible = value;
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
     * Obtiene el valor de la propiedad fechareporte.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFECHAREPORTE() {
        return fechareporte;
    }

    /**
     * Define el valor de la propiedad fechareporte.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFECHAREPORTE(XMLGregorianCalendar value) {
        this.fechareporte = value;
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
     * Obtiene el valor de la propiedad nodisponible.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Long }{@code >}
     *     
     */
    public JAXBElement<Long> getNODISPONIBLE() {
        return nodisponible;
    }

    /**
     * Define el valor de la propiedad nodisponible.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Long }{@code >}
     *     
     */
    public void setNODISPONIBLE(JAXBElement<Long> value) {
        this.nodisponible = value;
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

    /**
     * Obtiene el valor de la propiedad valuacion.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getVALUACION() {
        return valuacion;
    }

    /**
     * Define el valor de la propiedad valuacion.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setVALUACION(JAXBElement<Double> value) {
        this.valuacion = value;
    }

}
