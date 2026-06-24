
package com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para RepOperacionPOJO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="RepOperacionPOJO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="CUENTA_EFECTIVO" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="NOMBRE_FISCAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adeudoTotal" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="operaciones" type="{http://pojo.servicios}ArrayOfRepOpOperacionPOJO" minOccurs="0"/>
 *         &lt;element name="totalAbonos" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="totalCargos" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="cobranza" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="saldoMesActual" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="totalSaldoBalance" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="saldoInicial" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="saldoMesAnterior" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RepOperacionPOJO", propOrder = {
    "cuentaefectivo",
    "nombrefiscal",
    "adeudoTotal",
    "operaciones",
    "totalAbonos",
    "totalCargos",
    "cobranza",
    "saldoMesActual",
    "totalSaldoBalance",
    "saldoInicial",
    "saldoMesAnterior"
})
public class RepOperacionPOJO {

    @XmlElementRef(name = "CUENTA_EFECTIVO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> cuentaefectivo;
    @XmlElementRef(name = "NOMBRE_FISCAL", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> nombrefiscal;
    @XmlElementRef(name = "adeudoTotal", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> adeudoTotal;
    @XmlElementRef(name = "operaciones", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<ArrayOfRepOpOperacionPOJO> operaciones;
    @XmlElementRef(name = "totalAbonos", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> totalAbonos;
    @XmlElementRef(name = "totalCargos", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> totalCargos;
    @XmlElementRef(name = "cobranza", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> cobranza;
    @XmlElementRef(name = "saldoMesActual", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> saldoMesActual;
    @XmlElementRef(name = "totalSaldoBalance", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> totalSaldoBalance;
    @XmlElementRef(name = "saldoInicial", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> saldoInicial;
    @XmlElementRef(name = "saldoMesAnterior", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> saldoMesAnterior;

    /**
     * Obtiene el valor de la propiedad cuentaefectivo.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getCUENTAEFECTIVO() {
        return cuentaefectivo;
    }

    /**
     * Define el valor de la propiedad cuentaefectivo.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setCUENTAEFECTIVO(JAXBElement<Integer> value) {
        this.cuentaefectivo = value;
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
     * Obtiene el valor de la propiedad adeudoTotal.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getAdeudoTotal() {
        return adeudoTotal;
    }

    /**
     * Define el valor de la propiedad adeudoTotal.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setAdeudoTotal(JAXBElement<Double> value) {
        this.adeudoTotal = value;
    }

    /**
     * Obtiene el valor de la propiedad operaciones.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link ArrayOfRepOpOperacionPOJO }{@code >}
     *     
     */
    public JAXBElement<ArrayOfRepOpOperacionPOJO> getOperaciones() {
        return operaciones;
    }

    /**
     * Define el valor de la propiedad operaciones.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link ArrayOfRepOpOperacionPOJO }{@code >}
     *     
     */
    public void setOperaciones(JAXBElement<ArrayOfRepOpOperacionPOJO> value) {
        this.operaciones = value;
    }

    /**
     * Obtiene el valor de la propiedad totalAbonos.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getTotalAbonos() {
        return totalAbonos;
    }

    /**
     * Define el valor de la propiedad totalAbonos.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setTotalAbonos(JAXBElement<Double> value) {
        this.totalAbonos = value;
    }

    /**
     * Obtiene el valor de la propiedad totalCargos.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getTotalCargos() {
        return totalCargos;
    }

    /**
     * Define el valor de la propiedad totalCargos.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setTotalCargos(JAXBElement<Double> value) {
        this.totalCargos = value;
    }

    /**
     * Obtiene el valor de la propiedad cobranza.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getCobranza() {
        return cobranza;
    }

    /**
     * Define el valor de la propiedad cobranza.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setCobranza(JAXBElement<Double> value) {
        this.cobranza = value;
    }

    /**
     * Obtiene el valor de la propiedad saldoMesActual.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getSaldoMesActual() {
        return saldoMesActual;
    }

    /**
     * Define el valor de la propiedad saldoMesActual.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setSaldoMesActual(JAXBElement<Double> value) {
        this.saldoMesActual = value;
    }

    /**
     * Obtiene el valor de la propiedad totalSaldoBalance.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getTotalSaldoBalance() {
        return totalSaldoBalance;
    }

    /**
     * Define el valor de la propiedad totalSaldoBalance.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setTotalSaldoBalance(JAXBElement<Double> value) {
        this.totalSaldoBalance = value;
    }

    /**
     * Obtiene el valor de la propiedad saldoInicial.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getSaldoInicial() {
        return saldoInicial;
    }

    /**
     * Define el valor de la propiedad saldoInicial.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setSaldoInicial(JAXBElement<Double> value) {
        this.saldoInicial = value;
    }

    /**
     * Obtiene el valor de la propiedad saldoMesAnterior.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getSaldoMesAnterior() {
        return saldoMesAnterior;
    }

    /**
     * Define el valor de la propiedad saldoMesAnterior.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setSaldoMesAnterior(JAXBElement<Double> value) {
        this.saldoMesAnterior = value;
    }

}
