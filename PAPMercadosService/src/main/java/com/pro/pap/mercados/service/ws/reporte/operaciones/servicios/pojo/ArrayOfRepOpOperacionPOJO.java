
package com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ArrayOfRepOpOperacionPOJO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfRepOpOperacionPOJO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="RepOpOperacionPOJO" type="{http://pojo.servicios}RepOpOperacionPOJO" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfRepOpOperacionPOJO", propOrder = {
    "repOpOperacionPOJO"
})
public class ArrayOfRepOpOperacionPOJO {

    @XmlElement(name = "RepOpOperacionPOJO", nillable = true)
    protected List<RepOpOperacionPOJO> repOpOperacionPOJO;

    /**
     * Gets the value of the repOpOperacionPOJO property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the repOpOperacionPOJO property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getRepOpOperacionPOJO().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link RepOpOperacionPOJO }
     * 
     * 
     */
    public List<RepOpOperacionPOJO> getRepOpOperacionPOJO() {
        if (repOpOperacionPOJO == null) {
            repOpOperacionPOJO = new ArrayList<RepOpOperacionPOJO>();
        }
        return this.repOpOperacionPOJO;
    }

}
