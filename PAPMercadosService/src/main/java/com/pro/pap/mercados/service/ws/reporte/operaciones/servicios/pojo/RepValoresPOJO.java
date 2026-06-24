
package com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para RepValoresPOJO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="RepValoresPOJO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="CONTRATO" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="operaciones" type="{http://pojo.servicios}ArrayOfRepOpValoresPOJO" minOccurs="0"/>
 *         &lt;element name="NOMBRE_FISCAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RepValoresPOJO", propOrder = {
    "contrato",
    "operaciones",
    "nombrefiscal"
})
public class RepValoresPOJO {

    @XmlElementRef(name = "CONTRATO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> contrato;
    @XmlElementRef(name = "operaciones", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<ArrayOfRepOpValoresPOJO> operaciones;
    @XmlElementRef(name = "NOMBRE_FISCAL", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<String> nombrefiscal;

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
     * Obtiene el valor de la propiedad operaciones.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link ArrayOfRepOpValoresPOJO }{@code >}
     *     
     */
    public JAXBElement<ArrayOfRepOpValoresPOJO> getOperaciones() {
        return operaciones;
    }

    /**
     * Define el valor de la propiedad operaciones.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link ArrayOfRepOpValoresPOJO }{@code >}
     *     
     */
    public void setOperaciones(JAXBElement<ArrayOfRepOpValoresPOJO> value) {
        this.operaciones = value;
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

}
