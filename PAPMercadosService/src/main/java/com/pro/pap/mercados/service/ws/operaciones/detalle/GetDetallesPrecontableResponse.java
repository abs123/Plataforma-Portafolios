
package com.pro.pap.mercados.service.ws.operaciones.detalle;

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
 *         &lt;element name="getDetallesPrecontableResult" type="{http://pojo.servicios}DetallePrecontablePOJO"/>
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
    "getDetallesPrecontableResult"
})
@XmlRootElement(name = "getDetallesPrecontableResponse")
public class GetDetallesPrecontableResponse {

    @XmlElement(required = true, nillable = true)
    protected DetallePrecontablePOJO getDetallesPrecontableResult;

    /**
     * Obtiene el valor de la propiedad getDetallesPrecontableResult.
     * 
     * @return
     *     possible object is
     *     {@link DetallePrecontablePOJO }
     *     
     */
    public DetallePrecontablePOJO getGetDetallesPrecontableResult() {
        return getDetallesPrecontableResult;
    }

    /**
     * Define el valor de la propiedad getDetallesPrecontableResult.
     * 
     * @param value
     *     allowed object is
     *     {@link DetallePrecontablePOJO }
     *     
     */
    public void setGetDetallesPrecontableResult(DetallePrecontablePOJO value) {
        this.getDetallesPrecontableResult = value;
    }

}
