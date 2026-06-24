
package com.pro.pap.mercados.service.ws.operaciones.consulta;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import com.pro.pap.mercados.service.ws.operaciones.consulta.pojo.ArrayOfOpEfectivoPOJO;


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
 *         &lt;element name="getOperacionesEfectivoResult" type="{http://pojo.servicios}ArrayOfOpEfectivoPOJO"/>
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
    "getOperacionesEfectivoResult"
})
@XmlRootElement(name = "getOperacionesEfectivoResponse")
public class GetOperacionesEfectivoResponse {

    @XmlElement(required = true, nillable = true)
    protected ArrayOfOpEfectivoPOJO getOperacionesEfectivoResult;

    /**
     * Obtiene el valor de la propiedad getOperacionesEfectivoResult.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfOpEfectivoPOJO }
     *     
     */
    public ArrayOfOpEfectivoPOJO getGetOperacionesEfectivoResult() {
        return getOperacionesEfectivoResult;
    }

    /**
     * Define el valor de la propiedad getOperacionesEfectivoResult.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfOpEfectivoPOJO }
     *     
     */
    public void setGetOperacionesEfectivoResult(ArrayOfOpEfectivoPOJO value) {
        this.getOperacionesEfectivoResult = value;
    }

}
