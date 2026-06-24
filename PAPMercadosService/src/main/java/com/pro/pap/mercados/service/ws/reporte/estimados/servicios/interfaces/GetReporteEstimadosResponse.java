
package com.pro.pap.mercados.service.ws.reporte.estimados.servicios.interfaces;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import com.pro.pap.mercados.service.ws.reporte.estimados.servicios.pojo.ArrayOfRepEstimadosPOJO;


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
 *         &lt;element name="out" type="{http://pojo.servicios}ArrayOfRepEstimadosPOJO"/>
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
    "out"
})
@XmlRootElement(name = "getReporteEstimadosResponse")
public class GetReporteEstimadosResponse {

    @XmlElement(required = true, nillable = true)
    protected ArrayOfRepEstimadosPOJO out;

    /**
     * Obtiene el valor de la propiedad out.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfRepEstimadosPOJO }
     *     
     */
    public ArrayOfRepEstimadosPOJO getOut() {
        return out;
    }

    /**
     * Define el valor de la propiedad out.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfRepEstimadosPOJO }
     *     
     */
    public void setOut(ArrayOfRepEstimadosPOJO value) {
        this.out = value;
    }

}
