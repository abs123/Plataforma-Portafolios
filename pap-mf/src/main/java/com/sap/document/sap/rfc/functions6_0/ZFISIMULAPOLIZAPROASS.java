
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
@XmlRootElement(name = "ZFI_SIMULA_POLIZA_PROASS")
public class ZFISIMULAPOLIZAPROASS {

    @XmlElement(name = "T_CABECERA")
    protected ZFISIMULAPOLIZAPROASS.TCABECERA tcabecera;
    @XmlElement(name = "T_MENSAJES")
    protected ZFISIMULAPOLIZAPROASS.TMENSAJES tmensajes;
    @XmlElement(name = "T_POSICIONES")
    protected ZFISIMULAPOLIZAPROASS.TPOSICIONES tposiciones;

    /**
     * Gets the value of the tcabecera property.
     * 
     * @return
     *     possible object is
     *     {@link ZFISIMULAPOLIZAPROASS.TCABECERA }
     *     
     */
    public ZFISIMULAPOLIZAPROASS.TCABECERA getTCABECERA() {
        return tcabecera;
    }

    /**
     * Sets the value of the tcabecera property.
     * 
     * @param value
     *     allowed object is
     *     {@link ZFISIMULAPOLIZAPROASS.TCABECERA }
     *     
     */
    public void setTCABECERA(ZFISIMULAPOLIZAPROASS.TCABECERA value) {
        this.tcabecera = value;
    }

    /**
     * Gets the value of the tmensajes property.
     * 
     * @return
     *     possible object is
     *     {@link ZFISIMULAPOLIZAPROASS.TMENSAJES }
     *     
     */
    public ZFISIMULAPOLIZAPROASS.TMENSAJES getTMENSAJES() {
        return tmensajes;
    }

    /**
     * Sets the value of the tmensajes property.
     * 
     * @param value
     *     allowed object is
     *     {@link ZFISIMULAPOLIZAPROASS.TMENSAJES }
     *     
     */
    public void setTMENSAJES(ZFISIMULAPOLIZAPROASS.TMENSAJES value) {
        this.tmensajes = value;
    }

    /**
     * Gets the value of the tposiciones property.
     * 
     * @return
     *     possible object is
     *     {@link ZFISIMULAPOLIZAPROASS.TPOSICIONES }
     *     
     */
    public ZFISIMULAPOLIZAPROASS.TPOSICIONES getTPOSICIONES() {
        return tposiciones;
    }

    /**
     * Sets the value of the tposiciones property.
     * 
     * @param value
     *     allowed object is
     *     {@link ZFISIMULAPOLIZAPROASS.TPOSICIONES }
     *     
     */
    public void setTPOSICIONES(ZFISIMULAPOLIZAPROASS.TPOSICIONES value) {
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
