
package com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ArrayOfRepEfectivoPOJO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfRepEfectivoPOJO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="RepEfectivoPOJO" type="{http://pojo.servicios}RepEfectivoPOJO" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfRepEfectivoPOJO", propOrder = {
    "repEfectivoPOJO"
})
public class ArrayOfRepEfectivoPOJO {

    @XmlElement(name = "RepEfectivoPOJO", nillable = true)
    protected List<RepEfectivoPOJO> repEfectivoPOJO;

    /**
     * Gets the value of the repEfectivoPOJO property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the repEfectivoPOJO property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getRepEfectivoPOJO().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link RepEfectivoPOJO }
     * 
     * 
     */
    public List<RepEfectivoPOJO> getRepEfectivoPOJO() {
        if (repEfectivoPOJO == null) {
            repEfectivoPOJO = new ArrayList<RepEfectivoPOJO>();
        }
        return this.repEfectivoPOJO;
    }

}
