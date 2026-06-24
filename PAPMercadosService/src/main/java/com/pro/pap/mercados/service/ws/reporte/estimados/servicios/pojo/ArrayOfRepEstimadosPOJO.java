
package com.pro.pap.mercados.service.ws.reporte.estimados.servicios.pojo;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ArrayOfRepEstimadosPOJO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfRepEstimadosPOJO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="RepEstimadosPOJO" type="{http://pojo.servicios}RepEstimadosPOJO" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfRepEstimadosPOJO", propOrder = {
    "repEstimadosPOJO"
})
public class ArrayOfRepEstimadosPOJO {

    @XmlElement(name = "RepEstimadosPOJO", nillable = true)
    protected List<RepEstimadosPOJO> repEstimadosPOJO;

    /**
     * Gets the value of the repEstimadosPOJO property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the repEstimadosPOJO property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getRepEstimadosPOJO().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link RepEstimadosPOJO }
     * 
     * 
     */
    public List<RepEstimadosPOJO> getRepEstimadosPOJO() {
        if (repEstimadosPOJO == null) {
            repEstimadosPOJO = new ArrayList<RepEstimadosPOJO>();
        }
        return this.repEstimadosPOJO;
    }

}
