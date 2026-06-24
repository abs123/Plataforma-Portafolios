
package com.pro.pap.mercados.service.ws.operaciones.consulta.pojo;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ArrayOfOpEfectivoPOJO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfOpEfectivoPOJO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="OpEfectivoPOJO" type="{http://pojo.servicios}OpEfectivoPOJO" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfOpEfectivoPOJO", propOrder = {
    "opEfectivoPOJO"
})
public class ArrayOfOpEfectivoPOJO {

    @XmlElement(name = "OpEfectivoPOJO", nillable = true)
    protected List<OpEfectivoPOJO> opEfectivoPOJO;

    /**
     * Gets the value of the opEfectivoPOJO property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the opEfectivoPOJO property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getOpEfectivoPOJO().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link OpEfectivoPOJO }
     * 
     * 
     */
    public List<OpEfectivoPOJO> getOpEfectivoPOJO() {
        if (opEfectivoPOJO == null) {
            opEfectivoPOJO = new ArrayList<OpEfectivoPOJO>();
        }
        return this.opEfectivoPOJO;
    }

}
