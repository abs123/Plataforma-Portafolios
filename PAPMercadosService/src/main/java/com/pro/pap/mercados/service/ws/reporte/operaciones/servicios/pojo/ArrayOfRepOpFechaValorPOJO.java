
package com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ArrayOfRepOpFechaValorPOJO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfRepOpFechaValorPOJO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="RepOpFechaValorPOJO" type="{http://pojo.servicios}RepOpFechaValorPOJO" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfRepOpFechaValorPOJO", propOrder = {
    "repOpFechaValorPOJO"
})
public class ArrayOfRepOpFechaValorPOJO {

    @XmlElement(name = "RepOpFechaValorPOJO", nillable = true)
    protected List<RepOpFechaValorPOJO> repOpFechaValorPOJO;

    /**
     * Gets the value of the repOpFechaValorPOJO property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the repOpFechaValorPOJO property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getRepOpFechaValorPOJO().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link RepOpFechaValorPOJO }
     * 
     * 
     */
    public List<RepOpFechaValorPOJO> getRepOpFechaValorPOJO() {
        if (repOpFechaValorPOJO == null) {
            repOpFechaValorPOJO = new ArrayList<RepOpFechaValorPOJO>();
        }
        return this.repOpFechaValorPOJO;
    }

}
