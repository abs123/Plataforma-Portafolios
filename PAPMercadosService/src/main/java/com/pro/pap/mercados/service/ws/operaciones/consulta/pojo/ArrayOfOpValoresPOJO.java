
package com.pro.pap.mercados.service.ws.operaciones.consulta.pojo;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ArrayOfOpValoresPOJO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfOpValoresPOJO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="OpValoresPOJO" type="{http://pojo.servicios}OpValoresPOJO" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfOpValoresPOJO", propOrder = {
    "opValoresPOJO"
})
public class ArrayOfOpValoresPOJO {

    @XmlElement(name = "OpValoresPOJO", nillable = true)
    protected List<OpValoresPOJO> opValoresPOJO;

    /**
     * Gets the value of the opValoresPOJO property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the opValoresPOJO property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getOpValoresPOJO().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link OpValoresPOJO }
     * 
     * 
     */
    public List<OpValoresPOJO> getOpValoresPOJO() {
        if (opValoresPOJO == null) {
            opValoresPOJO = new ArrayList<OpValoresPOJO>();
        }
        return this.opValoresPOJO;
    }

}
