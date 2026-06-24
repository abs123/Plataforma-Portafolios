
package com.pro.pap.mercados.service.ws.reporte.indeval.servicios.pojo;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ArrayOfRepIndevalPOJO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfRepIndevalPOJO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="RepIndevalPOJO" type="{http://pojo.servicios}RepIndevalPOJO" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfRepIndevalPOJO", propOrder = {
    "repIndevalPOJO"
})
public class ArrayOfRepIndevalPOJO {

    @XmlElement(name = "RepIndevalPOJO", nillable = true)
    protected List<RepIndevalPOJO> repIndevalPOJO;

    /**
     * Gets the value of the repIndevalPOJO property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the repIndevalPOJO property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getRepIndevalPOJO().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link RepIndevalPOJO }
     * 
     * 
     */
    public List<RepIndevalPOJO> getRepIndevalPOJO() {
        if (repIndevalPOJO == null) {
            repIndevalPOJO = new ArrayList<RepIndevalPOJO>();
        }
        return this.repIndevalPOJO;
    }

}
