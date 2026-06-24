
package com.pro.pap.mercados.service.ws.operaciones.detalle;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ArrayOfAbonosPOJO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfAbonosPOJO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="AbonosPOJO" type="{http://pojo.servicios}AbonosPOJO" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfAbonosPOJO", propOrder = {
    "abonosPOJO"
})
public class ArrayOfAbonosPOJO {

    @XmlElement(name = "AbonosPOJO", nillable = true)
    protected List<AbonosPOJO> abonosPOJO;

    /**
     * Gets the value of the abonosPOJO property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the abonosPOJO property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAbonosPOJO().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AbonosPOJO }
     * 
     * 
     */
    public List<AbonosPOJO> getAbonosPOJO() {
        if (abonosPOJO == null) {
            abonosPOJO = new ArrayList<AbonosPOJO>();
        }
        return this.abonosPOJO;
    }

}
