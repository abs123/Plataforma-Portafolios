
package com.pro.pap.mercados.service.ws.operaciones.consulta;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para anonymous complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="cliente" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="usuario" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="contrato" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="estatus" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="filtroCampoValor" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="filtroValor" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="fechaInicialLiq" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="fechaFinalLiq" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
    "usuario",
    "contrato",
    "estatus",
    "filtroCampoValor",
    "filtroValor",
    "fechaInicialLiq",
    "fechaFinalLiq"
})
@XmlRootElement(name = "getOperacionesEfectivo")
public class GetOperacionesEfectivo {

    @XmlElement(required = true, nillable = true)
    protected String cliente;
    @XmlElement(required = true, nillable = true)
    protected String usuario;
    @XmlElement(required = true, type = Integer.class, nillable = true)
    protected Integer contrato;
    @XmlElement(required = true, nillable = true)
    protected String estatus;
    @XmlElement(required = true, nillable = true)
    protected String filtroCampoValor;
    @XmlElement(required = true, nillable = true)
    protected String filtroValor;
    @XmlElement(required = true, nillable = true)
    protected String fechaInicialLiq;
    @XmlElement(required = true, nillable = true)
    protected String fechaFinalLiq;

    /**
     * Obtiene el valor de la propiedad cliente.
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
     * Define el valor de la propiedad cliente.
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
     * Obtiene el valor de la propiedad usuario.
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
     * Define el valor de la propiedad usuario.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUsuario(String value) {
        this.usuario = value;
    }

    /**
     * Obtiene el valor de la propiedad contrato.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getContrato() {
        return contrato;
    }

    /**
     * Define el valor de la propiedad contrato.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setContrato(Integer value) {
        this.contrato = value;
    }

    /**
     * Obtiene el valor de la propiedad estatus.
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
     * Define el valor de la propiedad estatus.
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
     * Obtiene el valor de la propiedad filtroCampoValor.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFiltroCampoValor() {
        return filtroCampoValor;
    }

    /**
     * Define el valor de la propiedad filtroCampoValor.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFiltroCampoValor(String value) {
        this.filtroCampoValor = value;
    }

    /**
     * Obtiene el valor de la propiedad filtroValor.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFiltroValor() {
        return filtroValor;
    }

    /**
     * Define el valor de la propiedad filtroValor.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFiltroValor(String value) {
        this.filtroValor = value;
    }

    /**
     * Obtiene el valor de la propiedad fechaInicialLiq.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaInicialLiq() {
        return fechaInicialLiq;
    }

    /**
     * Define el valor de la propiedad fechaInicialLiq.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFechaInicialLiq(String value) {
        this.fechaInicialLiq = value;
    }

    /**
     * Obtiene el valor de la propiedad fechaFinalLiq.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaFinalLiq() {
        return fechaFinalLiq;
    }

    /**
     * Define el valor de la propiedad fechaFinalLiq.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFechaFinalLiq(String value) {
        this.fechaFinalLiq = value;
    }

}
