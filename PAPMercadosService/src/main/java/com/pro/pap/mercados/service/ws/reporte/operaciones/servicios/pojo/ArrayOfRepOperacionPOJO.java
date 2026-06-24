
package com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ArrayOfRepOperacionPOJO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfRepOperacionPOJO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="RepOperacionPOJO" type="{http://pojo.servicios}RepOperacionPOJO" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfRepOperacionPOJO", propOrder = {
    "repOperacionPOJO"
})
public class ArrayOfRepOperacionPOJO {

    @XmlElement(name = "RepOperacionPOJO", nillable = true)
    protected List<RepOperacionPOJO> repOperacionPOJO;

    /**
     * Gets the value of the repOperacionPOJO property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the repOperacionPOJO property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getRepOperacionPOJO().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link RepOperacionPOJO }
     * 
     * 
     */
    public List<RepOperacionPOJO> getRepOperacionPOJO() {
        if (repOperacionPOJO == null) {
            repOperacionPOJO = new ArrayList<RepOperacionPOJO>();
        }
        return this.repOperacionPOJO;
    }

}
