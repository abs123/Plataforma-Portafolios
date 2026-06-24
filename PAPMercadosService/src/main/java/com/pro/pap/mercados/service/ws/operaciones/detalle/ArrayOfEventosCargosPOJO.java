
package com.pro.pap.mercados.service.ws.operaciones.detalle;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ArrayOfEventosCargosPOJO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfEventosCargosPOJO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="EventosCargosPOJO" type="{http://pojo.servicios}EventosCargosPOJO" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfEventosCargosPOJO", propOrder = {
    "eventosCargosPOJO"
})
public class ArrayOfEventosCargosPOJO {

    @XmlElement(name = "EventosCargosPOJO", nillable = true)
    protected List<EventosCargosPOJO> eventosCargosPOJO;

    /**
     * Gets the value of the eventosCargosPOJO property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the eventosCargosPOJO property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getEventosCargosPOJO().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link EventosCargosPOJO }
     * 
     * 
     */
    public List<EventosCargosPOJO> getEventosCargosPOJO() {
        if (eventosCargosPOJO == null) {
            eventosCargosPOJO = new ArrayList<EventosCargosPOJO>();
        }
        return this.eventosCargosPOJO;
    }

}
