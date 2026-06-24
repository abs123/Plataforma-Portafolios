
package com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para RepEfectivoPOJO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="RepEfectivoPOJO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="saldoFinal" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="CUENTA_EFECTIVO" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="NOMBRE_FISCAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="operaciones" type="{http://pojo.servicios}ArrayOfRepOpEfectivoPOJO" minOccurs="0"/>
 *         &lt;element name="retenciones" type="{http://pojo.servicios}ArrayOfRepOpEfectivoPOJO" minOccurs="0"/>
 *         &lt;element name="totalAbonos" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="derechos" type="{http://pojo.servicios}ArrayOfRepOpEfectivoPOJO" minOccurs="0"/>
 *         &lt;element name="totalCargos" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="totalSaldoBalance" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="saldoInicial" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RepEfectivoPOJO", propOrder = {
    "saldoFinal",
    "cuentaefectivo",
    "nombrefiscal",
    "operaciones",
    "retenciones",
    "totalAbonos",
    "derechos",
    "totalCargos",
    "totalSaldoBalance",
    "saldoInicial"
})
public class RepEfectivoPOJO {

    @XmlElementRef(name = "saldoFinal", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> saldoFinal;
    @XmlElementRef(name = "CUENTA_EFECTIVO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> cuentaefectivo;
    @XmlElementRef(name = "NOMBRE_FISCAL", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> nombrefiscal;
    @XmlElementRef(name = "operaciones", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<ArrayOfRepOpEfectivoPOJO> operaciones;
    @XmlElementRef(name = "retenciones", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<ArrayOfRepOpEfectivoPOJO> retenciones;
    @XmlElementRef(name = "totalAbonos", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> totalAbonos;
    @XmlElementRef(name = "derechos", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<ArrayOfRepOpEfectivoPOJO> derechos;
    @XmlElementRef(name = "totalCargos", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> totalCargos;
    @XmlElementRef(name = "totalSaldoBalance", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> totalSaldoBalance;
    @XmlElementRef(name = "saldoInicial", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Double> saldoInicial;

    /**
     * Obtiene el valor de la propiedad saldoFinal.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public JAXBElement<Double> getSaldoFinal() {
        return saldoFinal;
    }

    /**
     * Define el valor de la propiedad saldoFinal.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Double }{@code >}
     *     
     */
    public void setSaldoFinal(JAXBElement<Double> value) {
        this.saldoFinal = value;
    }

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
     * Obtiene el valor de la propiedad operaciones.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link ArrayOfRepOpEfectivoPOJO }{@code >}
     *     
     */
    public JAXBElement<ArrayOfRepOpEfectivoPOJO> getOperaciones() {
        return operaciones;
    }

    /**
     * Define el valor de la propiedad operaciones.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link ArrayOfRepOpEfectivoPOJO }{@code >}
     *     
     */
    public void setOperaciones(JAXBElement<ArrayOfRepOpEfectivoPOJO> value) {
        this.operaciones = value;
    }

    /**
     * Obtiene el valor de la propiedad retenciones.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link ArrayOfRepOpEfectivoPOJO }{@code >}
     *     
     */
    public JAXBElement<ArrayOfRepOpEfectivoPOJO> getRetenciones() {
        return retenciones;
    }

    /**
     * Define el valor de la propiedad retenciones.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link ArrayOfRepOpEfectivoPOJO }{@code >}
     *     
     */
    public void setRetenciones(JAXBElement<ArrayOfRepOpEfectivoPOJO> value) {
        this.retenciones = value;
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
     * Obtiene el valor de la propiedad derechos.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link ArrayOfRepOpEfectivoPOJO }{@code >}
     *     
     */
    public JAXBElement<ArrayOfRepOpEfectivoPOJO> getDerechos() {
        return derechos;
    }

    /**
     * Define el valor de la propiedad derechos.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link ArrayOfRepOpEfectivoPOJO }{@code >}
     *     
     */
    public void setDerechos(JAXBElement<ArrayOfRepOpEfectivoPOJO> value) {
        this.derechos = value;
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

}
