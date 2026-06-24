
package com.pro.pap.mercados.service.ws.operaciones.consulta;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import com.pro.pap.mercados.service.ws.operaciones.consulta.pojo.ArrayOfOpValoresPOJO;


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
 *         &lt;element name="getOperacionesValoresResult" type="{http://pojo.servicios}ArrayOfOpValoresPOJO"/>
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
    "getOperacionesValoresResult"
})
@XmlRootElement(name = "getOperacionesValoresResponse")
public class GetOperacionesValoresResponse {

    @XmlElement(required = true, nillable = true)
    protected ArrayOfOpValoresPOJO getOperacionesValoresResult;

    /**
     * Obtiene el valor de la propiedad getOperacionesValoresResult.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfOpValoresPOJO }
     *     
     */
    public ArrayOfOpValoresPOJO getGetOperacionesValoresResult() {
        return getOperacionesValoresResult;
    }

    /**
     * Define el valor de la propiedad getOperacionesValoresResult.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfOpValoresPOJO }
     *     
     */
    public void setGetOperacionesValoresResult(ArrayOfOpValoresPOJO value) {
        this.getOperacionesValoresResult = value;
    }

}
