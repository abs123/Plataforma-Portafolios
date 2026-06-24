
package com.pro.pap.mercados.service.ws.derechos;

import java.math.BigDecimal;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Java class for DerechoAplicadoPOJO complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="DerechoAplicadoPOJO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="NCupon" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="NEmisora" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NSerie" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NTipoValor" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NTitulos" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="cliente" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="contrato" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="cupon" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="descTipoDerecho" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="descTipoDerechoIngles" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="emisora" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="estatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="fechaLiquidacion" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="fechaOpera" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="importeBruto" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         &lt;element name="importeNeto" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         &lt;element name="impuesto" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         &lt;element name="indCargoAbono" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="porcentajeAmortizacion" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         &lt;element name="precio" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         &lt;element name="premio" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         &lt;element name="razon" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         &lt;element name="serie" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="tipoDerecho" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="tipoValor" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="titulos" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="titulosAdicionales" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DerechoAplicadoPOJO", propOrder = {
    "nCupon",
    "nEmisora",
    "nSerie",
    "nTipoValor",
    "nTitulos",
    "cliente",
    "contrato",
    "cupon",
    "descTipoDerecho",
    "descTipoDerechoIngles",
    "emisora",
    "estatus",
    "fechaLiquidacion",
    "fechaOpera",
    "importeBruto",
    "importeNeto",
    "impuesto",
    "indCargoAbono",
    "porcentajeAmortizacion",
    "precio",
    "premio",
    "razon",
    "serie",
    "tipoDerecho",
    "tipoValor",
    "titulos",
    "titulosAdicionales"
})
public class DerechoAplicadoPOJO {

    @XmlElementRef(name = "NCupon", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> nCupon;
    @XmlElementRef(name = "NEmisora", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> nEmisora;
    @XmlElementRef(name = "NSerie", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> nSerie;
    @XmlElementRef(name = "NTipoValor", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> nTipoValor;
    @XmlElementRef(name = "NTitulos", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Long> nTitulos;
    @XmlElementRef(name = "cliente", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> cliente;
    @XmlElementRef(name = "contrato", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> contrato;
    @XmlElementRef(name = "cupon", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> cupon;
    @XmlElementRef(name = "descTipoDerecho", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> descTipoDerecho;
    @XmlElementRef(name = "descTipoDerechoIngles", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> descTipoDerechoIngles;
    @XmlElementRef(name = "emisora", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> emisora;
    @XmlElementRef(name = "estatus", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> estatus;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fechaLiquidacion;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fechaOpera;
    @XmlElementRef(name = "importeBruto", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> importeBruto;
    @XmlElementRef(name = "importeNeto", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> importeNeto;
    @XmlElementRef(name = "impuesto", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> impuesto;
    @XmlElementRef(name = "indCargoAbono", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> indCargoAbono;
    @XmlElementRef(name = "porcentajeAmortizacion", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> porcentajeAmortizacion;
    @XmlElementRef(name = "precio", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> precio;
    @XmlElementRef(name = "premio", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> premio;
    @XmlElementRef(name = "razon", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> razon;
    @XmlElementRef(name = "serie", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> serie;
    @XmlElementRef(name = "tipoDerecho", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> tipoDerecho;
    @XmlElementRef(name = "tipoValor", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> tipoValor;
    @XmlElementRef(name = "titulos", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Long> titulos;
    @XmlElementRef(name = "titulosAdicionales", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Long> titulosAdicionales;

    /**
     * Gets the value of the nCupon property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getNCupon() {
        return nCupon;
    }

    /**
     * Sets the value of the nCupon property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setNCupon(JAXBElement<Integer> value) {
        this.nCupon = value;
    }

    /**
     * Gets the value of the nEmisora property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getNEmisora() {
        return nEmisora;
    }

    /**
     * Sets the value of the nEmisora property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setNEmisora(JAXBElement<String> value) {
        this.nEmisora = value;
    }

    /**
     * Gets the value of the nSerie property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getNSerie() {
        return nSerie;
    }

    /**
     * Sets the value of the nSerie property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setNSerie(JAXBElement<String> value) {
        this.nSerie = value;
    }

    /**
     * Gets the value of the nTipoValor property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getNTipoValor() {
        return nTipoValor;
    }

    /**
     * Sets the value of the nTipoValor property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setNTipoValor(JAXBElement<String> value) {
        this.nTipoValor = value;
    }

    /**
     * Gets the value of the nTitulos property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Long }{@code >}
     *     
     */
    public JAXBElement<Long> getNTitulos() {
        return nTitulos;
    }

    /**
     * Sets the value of the nTitulos property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Long }{@code >}
     *     
     */
    public void setNTitulos(JAXBElement<Long> value) {
        this.nTitulos = value;
    }

    /**
     * Gets the value of the cliente property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCliente() {
        return cliente;
    }

    /**
     * Sets the value of the cliente property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCliente(JAXBElement<String> value) {
        this.cliente = value;
    }

    /**
     * Gets the value of the contrato property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getContrato() {
        return contrato;
    }

    /**
     * Sets the value of the contrato property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setContrato(JAXBElement<Integer> value) {
        this.contrato = value;
    }

    /**
     * Gets the value of the cupon property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getCupon() {
        return cupon;
    }

    /**
     * Sets the value of the cupon property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setCupon(JAXBElement<Integer> value) {
        this.cupon = value;
    }

    /**
     * Gets the value of the descTipoDerecho property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getDescTipoDerecho() {
        return descTipoDerecho;
    }

    /**
     * Sets the value of the descTipoDerecho property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setDescTipoDerecho(JAXBElement<String> value) {
        this.descTipoDerecho = value;
    }

    /**
     * Gets the value of the descTipoDerechoIngles property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getDescTipoDerechoIngles() {
        return descTipoDerechoIngles;
    }

    /**
     * Sets the value of the descTipoDerechoIngles property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setDescTipoDerechoIngles(JAXBElement<String> value) {
        this.descTipoDerechoIngles = value;
    }

    /**
     * Gets the value of the emisora property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getEmisora() {
        return emisora;
    }

    /**
     * Sets the value of the emisora property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setEmisora(JAXBElement<String> value) {
        this.emisora = value;
    }

    /**
     * Gets the value of the estatus property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getEstatus() {
        return estatus;
    }

    /**
     * Sets the value of the estatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setEstatus(JAXBElement<String> value) {
        this.estatus = value;
    }

    /**
     * Gets the value of the fechaLiquidacion property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFechaLiquidacion() {
        return fechaLiquidacion;
    }

    /**
     * Sets the value of the fechaLiquidacion property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFechaLiquidacion(XMLGregorianCalendar value) {
        this.fechaLiquidacion = value;
    }

    /**
     * Gets the value of the fechaOpera property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFechaOpera() {
        return fechaOpera;
    }

    /**
     * Sets the value of the fechaOpera property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFechaOpera(XMLGregorianCalendar value) {
        this.fechaOpera = value;
    }

    /**
     * Gets the value of the importeBruto property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getImporteBruto() {
        return importeBruto;
    }

    /**
     * Sets the value of the importeBruto property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setImporteBruto(JAXBElement<BigDecimal> value) {
        this.importeBruto = value;
    }

    /**
     * Gets the value of the importeNeto property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getImporteNeto() {
        return importeNeto;
    }

    /**
     * Sets the value of the importeNeto property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setImporteNeto(JAXBElement<BigDecimal> value) {
        this.importeNeto = value;
    }

    /**
     * Gets the value of the impuesto property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getImpuesto() {
        return impuesto;
    }

    /**
     * Sets the value of the impuesto property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setImpuesto(JAXBElement<BigDecimal> value) {
        this.impuesto = value;
    }

    /**
     * Gets the value of the indCargoAbono property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIndCargoAbono() {
        return indCargoAbono;
    }

    /**
     * Sets the value of the indCargoAbono property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIndCargoAbono(JAXBElement<String> value) {
        this.indCargoAbono = value;
    }

    /**
     * Gets the value of the porcentajeAmortizacion property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getPorcentajeAmortizacion() {
        return porcentajeAmortizacion;
    }

    /**
     * Sets the value of the porcentajeAmortizacion property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setPorcentajeAmortizacion(JAXBElement<BigDecimal> value) {
        this.porcentajeAmortizacion = value;
    }

    /**
     * Gets the value of the precio property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getPrecio() {
        return precio;
    }

    /**
     * Sets the value of the precio property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setPrecio(JAXBElement<BigDecimal> value) {
        this.precio = value;
    }

    /**
     * Gets the value of the premio property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getPremio() {
        return premio;
    }

    /**
     * Sets the value of the premio property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setPremio(JAXBElement<BigDecimal> value) {
        this.premio = value;
    }

    /**
     * Gets the value of the razon property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getRazon() {
        return razon;
    }

    /**
     * Sets the value of the razon property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setRazon(JAXBElement<BigDecimal> value) {
        this.razon = value;
    }

    /**
     * Gets the value of the serie property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getSerie() {
        return serie;
    }

    /**
     * Sets the value of the serie property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setSerie(JAXBElement<String> value) {
        this.serie = value;
    }

    /**
     * Gets the value of the tipoDerecho property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getTipoDerecho() {
        return tipoDerecho;
    }

    /**
     * Sets the value of the tipoDerecho property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setTipoDerecho(JAXBElement<Integer> value) {
        this.tipoDerecho = value;
    }

    /**
     * Gets the value of the tipoValor property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getTipoValor() {
        return tipoValor;
    }

    /**
     * Sets the value of the tipoValor property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTipoValor(JAXBElement<String> value) {
        this.tipoValor = value;
    }

    /**
     * Gets the value of the titulos property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Long }{@code >}
     *     
     */
    public JAXBElement<Long> getTitulos() {
        return titulos;
    }

    /**
     * Sets the value of the titulos property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Long }{@code >}
     *     
     */
    public void setTitulos(JAXBElement<Long> value) {
        this.titulos = value;
    }

    /**
     * Gets the value of the titulosAdicionales property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Long }{@code >}
     *     
     */
    public JAXBElement<Long> getTitulosAdicionales() {
        return titulosAdicionales;
    }

    /**
     * Sets the value of the titulosAdicionales property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Long }{@code >}
     *     
     */
    public void setTitulosAdicionales(JAXBElement<Long> value) {
        this.titulosAdicionales = value;
    }

}
