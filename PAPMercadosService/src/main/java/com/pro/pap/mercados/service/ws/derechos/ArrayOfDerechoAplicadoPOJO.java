
package com.pro.pap.mercados.service.ws.derechos;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ArrayOfDerechoAplicadoPOJO complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfDerechoAplicadoPOJO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="DerechoAplicadoPOJO" type="{http://pojo.servicios}DerechoAplicadoPOJO" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfDerechoAplicadoPOJO", propOrder = {
    "derechoAplicadoPOJO"
})
public class ArrayOfDerechoAplicadoPOJO {

    @XmlElement(name = "DerechoAplicadoPOJO", nillable = true)
    protected List<DerechoAplicadoPOJO> derechoAplicadoPOJO;

    /**
     * Gets the value of the derechoAplicadoPOJO property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the derechoAplicadoPOJO property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDerechoAplicadoPOJO().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DerechoAplicadoPOJO }
     * 
     * 
     */
    public List<DerechoAplicadoPOJO> getDerechoAplicadoPOJO() {
        if (derechoAplicadoPOJO == null) {
            derechoAplicadoPOJO = new ArrayList<DerechoAplicadoPOJO>();
        }
        return this.derechoAplicadoPOJO;
    }

}
