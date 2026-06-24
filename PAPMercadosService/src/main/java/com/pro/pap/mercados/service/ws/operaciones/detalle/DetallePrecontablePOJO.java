
package com.pro.pap.mercados.service.ws.operaciones.detalle;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para DetallePrecontablePOJO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="DetallePrecontablePOJO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="ABONOS" type="{http://pojo.servicios}ArrayOfAbonosPOJO" minOccurs="0"/>
 *         &lt;element name="ABONOSEVENTO" type="{http://pojo.servicios}ArrayOfEventosAbonosPOJO" minOccurs="0"/>
 *         &lt;element name="CARGOS" type="{http://pojo.servicios}ArrayOfCargosPOJO" minOccurs="0"/>
 *         &lt;element name="CARGOSEVENTO" type="{http://pojo.servicios}ArrayOfEventosCargosPOJO" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DetallePrecontablePOJO", propOrder = {
    "abonos",
    "abonosevento",
    "cargos",
    "cargosevento"
})
public class DetallePrecontablePOJO {

    @XmlElementRef(name = "ABONOS", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<ArrayOfAbonosPOJO> abonos;
    @XmlElementRef(name = "ABONOSEVENTO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<ArrayOfEventosAbonosPOJO> abonosevento;
    @XmlElementRef(name = "CARGOS", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<ArrayOfCargosPOJO> cargos;
    @XmlElementRef(name = "CARGOSEVENTO", namespace = "http://pojo.servicios", type = JAXBElement.class, required = false)
    protected JAXBElement<ArrayOfEventosCargosPOJO> cargosevento;

    /**
     * Obtiene el valor de la propiedad abonos.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link ArrayOfAbonosPOJO }{@code >}
     *     
     */
    public JAXBElement<ArrayOfAbonosPOJO> getABONOS() {
        return abonos;
    }

    /**
     * Define el valor de la propiedad abonos.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link ArrayOfAbonosPOJO }{@code >}
     *     
     */
    public void setABONOS(JAXBElement<ArrayOfAbonosPOJO> value) {
        this.abonos = value;
    }

    /**
     * Obtiene el valor de la propiedad abonosevento.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link ArrayOfEventosAbonosPOJO }{@code >}
     *     
     */
    public JAXBElement<ArrayOfEventosAbonosPOJO> getABONOSEVENTO() {
        return abonosevento;
    }

    /**
     * Define el valor de la propiedad abonosevento.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link ArrayOfEventosAbonosPOJO }{@code >}
     *     
     */
    public void setABONOSEVENTO(JAXBElement<ArrayOfEventosAbonosPOJO> value) {
        this.abonosevento = value;
    }

    /**
     * Obtiene el valor de la propiedad cargos.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link ArrayOfCargosPOJO }{@code >}
     *     
     */
    public JAXBElement<ArrayOfCargosPOJO> getCARGOS() {
        return cargos;
    }

    /**
     * Define el valor de la propiedad cargos.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link ArrayOfCargosPOJO }{@code >}
     *     
     */
    public void setCARGOS(JAXBElement<ArrayOfCargosPOJO> value) {
        this.cargos = value;
    }

    /**
     * Obtiene el valor de la propiedad cargosevento.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link ArrayOfEventosCargosPOJO }{@code >}
     *     
     */
    public JAXBElement<ArrayOfEventosCargosPOJO> getCARGOSEVENTO() {
        return cargosevento;
    }

    /**
     * Define el valor de la propiedad cargosevento.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link ArrayOfEventosCargosPOJO }{@code >}
     *     
     */
    public void setCARGOSEVENTO(JAXBElement<ArrayOfEventosCargosPOJO> value) {
        this.cargosevento = value;
    }

}
