
package com.sap.document.sap.rfc.functions6_0;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for anonymous complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="E_MENSAJE" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="132"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="E_POLIZA" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="10"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="E_RETORNO" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="4"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="T_CABECERA" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="item" type="{urn:sap-com:document:sap:rfc:functions}ZFI_SIMUL_CAMPC" maxOccurs="unbounded" minOccurs="0"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="T_MENSAJES" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="item" type="{urn:sap-com:document:sap:rfc:functions}ZBAPIRET2" maxOccurs="unbounded" minOccurs="0"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="T_POSICIONES" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="item" type="{urn:sap-com:document:sap:rfc:functions}ZFI_SIMUL_CAMPP" maxOccurs="unbounded" minOccurs="0"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {

})
@XmlRootElement(name = "ZFI_SIMULA_POLIZA_PROASS.Response")
public class ZFISIMULAPOLIZAPROASSResponse {

    @XmlElement(name = "E_MENSAJE")
    protected String emensaje;
    @XmlElement(name = "E_POLIZA")
    protected String epoliza;
    @XmlElement(name = "E_RETORNO")
    protected String eretorno;
    @XmlElement(name = "T_CABECERA")
    protected ZFISIMULAPOLIZAPROASSResponse.TCABECERA tcabecera;
    @XmlElement(name = "T_MENSAJES")
    protected ZFISIMULAPOLIZAPROASSResponse.TMENSAJES tmensajes;
    @XmlElement(name = "T_POSICIONES")
    protected ZFISIMULAPOLIZAPROASSResponse.TPOSICIONES tposiciones;

    /**
     * Gets the value of the emensaje property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEMENSAJE() {
        return emensaje;
    }

    /**
     * Sets the value of the emensaje property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEMENSAJE(String value) {
        this.emensaje = value;
    }

    /**
     * Gets the value of the epoliza property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEPOLIZA() {
        return epoliza;
    }

    /**
     * Sets the value of the epoliza property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEPOLIZA(String value) {
        this.epoliza = value;
    }

    /**
     * Gets the value of the eretorno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getERETORNO() {
        return eretorno;
    }

    /**
     * Sets the value of the eretorno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setERETORNO(String value) {
        this.eretorno = value;
    }

    /**
     * Gets the value of the tcabecera property.
     * 
     * @return
     *     possible object is
     *     {@link ZFISIMULAPOLIZAPROASSResponse.TCABECERA }
     *     
     */
    public ZFISIMULAPOLIZAPROASSResponse.TCABECERA getTCABECERA() {
        return tcabecera;
    }

    /**
     * Sets the value of the tcabecera property.
     * 
     * @param value
     *     allowed object is
     *     {@link ZFISIMULAPOLIZAPROASSResponse.TCABECERA }
     *     
     */
    public void setTCABECERA(ZFISIMULAPOLIZAPROASSResponse.TCABECERA value) {
        this.tcabecera = value;
    }

    /**
     * Gets the value of the tmensajes property.
     * 
     * @return
     *     possible object is
     *     {@link ZFISIMULAPOLIZAPROASSResponse.TMENSAJES }
     *     
     */
    public ZFISIMULAPOLIZAPROASSResponse.TMENSAJES getTMENSAJES() {
        return tmensajes;
    }

    /**
     * Sets the value of the tmensajes property.
     * 
     * @param value
     *     allowed object is
     *     {@link ZFISIMULAPOLIZAPROASSResponse.TMENSAJES }
     *     
     */
    public void setTMENSAJES(ZFISIMULAPOLIZAPROASSResponse.TMENSAJES value) {
        this.tmensajes = value;
    }

    /**
     * Gets the value of the tposiciones property.
     * 
     * @return
     *     possible object is
     *     {@link ZFISIMULAPOLIZAPROASSResponse.TPOSICIONES }
     *     
     */
    public ZFISIMULAPOLIZAPROASSResponse.TPOSICIONES getTPOSICIONES() {
        return tposiciones;
    }

    /**
     * Sets the value of the tposiciones property.
     * 
     * @param value
     *     allowed object is
     *     {@link ZFISIMULAPOLIZAPROASSResponse.TPOSICIONES }
     *     
     */
    public void setTPOSICIONES(ZFISIMULAPOLIZAPROASSResponse.TPOSICIONES value) {
        this.tposiciones = value;
    }


    /**
     * <p>Java class for anonymous complex type.
     * 
     * <p>The following schema fragment specifies the expected content contained within this class.
     * 
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;sequence>
     *         &lt;element name="item" type="{urn:sap-com:document:sap:rfc:functions}ZFI_SIMUL_CAMPC" maxOccurs="unbounded" minOccurs="0"/>
     *       &lt;/sequence>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "item"
    })
    public static class TCABECERA {

        protected List<ZFISIMULCAMPC> item;

        /**
         * Gets the value of the item property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the item property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getItem().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ZFISIMULCAMPC }
         * 
         * 
         */
        public List<ZFISIMULCAMPC> getItem() {
            if (item == null) {
                item = new ArrayList<ZFISIMULCAMPC>();
            }
            return this.item;
        }

    }


    /**
     * <p>Java class for anonymous complex type.
     * 
     * <p>The following schema fragment specifies the expected content contained within this class.
     * 
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;sequence>
     *         &lt;element name="item" type="{urn:sap-com:document:sap:rfc:functions}ZBAPIRET2" maxOccurs="unbounded" minOccurs="0"/>
     *       &lt;/sequence>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "item"
    })
    public static class TMENSAJES {

        protected List<ZBAPIRET2> item;

        /**
         * Gets the value of the item property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the item property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getItem().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ZBAPIRET2 }
         * 
         * 
         */
        public List<ZBAPIRET2> getItem() {
            if (item == null) {
                item = new ArrayList<ZBAPIRET2>();
            }
            return this.item;
        }

    }


    /**
     * <p>Java class for anonymous complex type.
     * 
     * <p>The following schema fragment specifies the expected content contained within this class.
     * 
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;sequence>
     *         &lt;element name="item" type="{urn:sap-com:document:sap:rfc:functions}ZFI_SIMUL_CAMPP" maxOccurs="unbounded" minOccurs="0"/>
     *       &lt;/sequence>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "item"
    })
    public static class TPOSICIONES {

        protected List<ZFISIMULCAMPP> item;

        /**
         * Gets the value of the item property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the item property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getItem().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ZFISIMULCAMPP }
         * 
         * 
         */
        public List<ZFISIMULCAMPP> getItem() {
            if (item == null) {
                item = new ArrayList<ZFISIMULCAMPP>();
            }
            return this.item;
        }

    }

}
