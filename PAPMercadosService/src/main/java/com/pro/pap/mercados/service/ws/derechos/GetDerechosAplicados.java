
package com.pro.pap.mercados.service.ws.derechos;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for anonymous complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="cliente" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="estatus" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="tipoDerecho" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="emisora" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="serie" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="fechaInicial" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="fechaFinal" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="usuario" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "cliente",
    "estatus",
    "tipoDerecho",
    "emisora",
    "serie",
    "fechaInicial",
    "fechaFinal",
    "usuario"
})
@XmlRootElement(name = "getDerechosAplicados", namespace = "http://interfaces.servicios")
public class GetDerechosAplicados {

    @XmlElement(namespace = "http://interfaces.servicios", required = true, nillable = true)
    protected String cliente;
    @XmlElement(namespace = "http://interfaces.servicios", required = true, nillable = true)
    protected String estatus;
    @XmlElement(namespace = "http://interfaces.servicios", required = true, type = Integer.class, nillable = true)
    protected Integer tipoDerecho;
    @XmlElement(namespace = "http://interfaces.servicios", required = true, nillable = true)
    protected String emisora;
    @XmlElement(namespace = "http://interfaces.servicios", required = true, nillable = true)
    protected String serie;
    @XmlElement(namespace = "http://interfaces.servicios", required = true, nillable = true)
    protected String fechaInicial;
    @XmlElement(namespace = "http://interfaces.servicios", required = true, nillable = true)
    protected String fechaFinal;
    @XmlElement(namespace = "http://interfaces.servicios", required = true, nillable = true)
    protected String usuario;

    /**
     * Gets the value of the cliente property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCliente() {
        return cliente;
    }

    /**
     * Sets the value of the cliente property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCliente(String value) {
        this.cliente = value;
    }

    /**
     * Gets the value of the estatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEstatus() {
        return estatus;
    }

    /**
     * Sets the value of the estatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEstatus(String value) {
        this.estatus = value;
    }

    /**
     * Gets the value of the tipoDerecho property.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getTipoDerecho() {
        return tipoDerecho;
    }

    /**
     * Sets the value of the tipoDerecho property.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setTipoDerecho(Integer value) {
        this.tipoDerecho = value;
    }

    /**
     * Gets the value of the emisora property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEmisora() {
        return emisora;
    }

    /**
     * Sets the value of the emisora property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEmisora(String value) {
        this.emisora = value;
    }

    /**
     * Gets the value of the serie property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSerie() {
        return serie;
    }

    /**
     * Sets the value of the serie property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSerie(String value) {
        this.serie = value;
    }

    /**
     * Gets the value of the fechaInicial property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaInicial() {
        return fechaInicial;
    }

    /**
     * Sets the value of the fechaInicial property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFechaInicial(String value) {
        this.fechaInicial = value;
    }

    /**
     * Gets the value of the fechaFinal property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaFinal() {
        return fechaFinal;
    }

    /**
     * Sets the value of the fechaFinal property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFechaFinal(String value) {
        this.fechaFinal = value;
    }

    /**
     * Gets the value of the usuario property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUsuario() {
        return usuario;
    }

    /**
     * Sets the value of the usuario property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUsuario(String value) {
        this.usuario = value;
    }

}
