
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
 *         &lt;element name="I_B64DATA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="I_TCABEC" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="5"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="ZST_PROASSET" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="item" type="{urn:sap-com:document:sap:rfc:functions}ZST_PROASSET" maxOccurs="unbounded" minOccurs="0"/>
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
@XmlRootElement(name = "ZFI_REGISTRA_POLIZA_PROASSET")
public class ZFIREGISTRAPOLIZAPROASSET {

    @XmlElement(name = "I_B64DATA")
    protected String ib64DATA;
    @XmlElement(name = "I_TCABEC")
    protected String itcabec;
    @XmlElement(name = "ZST_PROASSET")
    protected ZFIREGISTRAPOLIZAPROASSET.ZSTPROASSET zstproasset;

    /**
     * Gets the value of the ib64DATA property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIB64DATA() {
        return ib64DATA;
    }

    /**
     * Sets the value of the ib64DATA property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIB64DATA(String value) {
        this.ib64DATA = value;
    }

    /**
     * Gets the value of the itcabec property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getITCABEC() {
        return itcabec;
    }

    /**
     * Sets the value of the itcabec property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setITCABEC(String value) {
        this.itcabec = value;
    }

    /**
     * Gets the value of the zstproasset property.
     * 
     * @return
     *     possible object is
     *     {@link ZFIREGISTRAPOLIZAPROASSET.ZSTPROASSET }
     *     
     */
    public ZFIREGISTRAPOLIZAPROASSET.ZSTPROASSET getZSTPROASSET() {
        return zstproasset;
    }

    /**
     * Sets the value of the zstproasset property.
     * 
     * @param value
     *     allowed object is
     *     {@link ZFIREGISTRAPOLIZAPROASSET.ZSTPROASSET }
     *     
     */
    public void setZSTPROASSET(ZFIREGISTRAPOLIZAPROASSET.ZSTPROASSET value) {
        this.zstproasset = value;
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
     *         &lt;element name="item" type="{urn:sap-com:document:sap:rfc:functions}ZST_PROASSET" maxOccurs="unbounded" minOccurs="0"/>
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
    public static class ZSTPROASSET {

        protected List<ZSTPROASSET> item;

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
         * {@link com.sap.document.sap.rfc.functions.ZSTPROASSET }
         * 
         * 
         */
        public List<ZSTPROASSET> getItem() {
            if (item == null) {
                item = new ArrayList<ZSTPROASSET>();
            }
            return this.item;
        }

    }

}
