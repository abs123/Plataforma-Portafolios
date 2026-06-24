
package com.pro.pap.mercados.service.ws.cuentas;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ArrayOfCtaChequeraPOJO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfCtaChequeraPOJO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="CtaChequeraPOJO" type="{http://pojo.servicios}CtaChequeraPOJO" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfCtaChequeraPOJO", propOrder = {
    "ctaChequeraPOJO"
})
public class ArrayOfCtaChequeraPOJO {

    @XmlElement(name = "CtaChequeraPOJO", nillable = true)
    protected List<CtaChequeraPOJO> ctaChequeraPOJO;

    /**
     * Gets the value of the ctaChequeraPOJO property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the ctaChequeraPOJO property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCtaChequeraPOJO().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CtaChequeraPOJO }
     * 
     * 
     */
    public List<CtaChequeraPOJO> getCtaChequeraPOJO() {
        if (ctaChequeraPOJO == null) {
            ctaChequeraPOJO = new ArrayList<CtaChequeraPOJO>();
        }
        return this.ctaChequeraPOJO;
    }

}
