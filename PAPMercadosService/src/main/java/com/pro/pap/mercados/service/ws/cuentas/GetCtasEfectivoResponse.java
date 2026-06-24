
package com.pro.pap.mercados.service.ws.cuentas;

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
 *         &lt;element name="getCtasEfectivoResult" type="{http://pojo.servicios}ArrayOfCtaEfectivoPOJO"/>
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
    "getCtasEfectivoResult"
})
@XmlRootElement(name = "getCtasEfectivoResponse", namespace = "http://servicios")
public class GetCtasEfectivoResponse {

    @XmlElement(namespace = "http://servicios", required = true, nillable = true)
    protected ArrayOfCtaEfectivoPOJO getCtasEfectivoResult;

    /**
     * Obtiene el valor de la propiedad getCtasEfectivoResult.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfCtaEfectivoPOJO }
     *     
     */
    public ArrayOfCtaEfectivoPOJO getGetCtasEfectivoResult() {
        return getCtasEfectivoResult;
    }

    /**
     * Define el valor de la propiedad getCtasEfectivoResult.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfCtaEfectivoPOJO }
     *     
     */
    public void setGetCtasEfectivoResult(ArrayOfCtaEfectivoPOJO value) {
        this.getCtasEfectivoResult = value;
    }

}
