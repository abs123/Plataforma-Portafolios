
package com.sap.document.sap.rfc.functions6_0;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ZFI_SIMUL_CAMPP complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ZFI_SIMUL_CAMPP">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="BSCHL" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="2"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="HKONT" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="10"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="WRBTR" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="16"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="SGTXT" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="50"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ZFI_SIMUL_CAMPP", propOrder = {
    "bschl",
    "hkont",
    "wrbtr",
    "sgtxt"
})
public class ZFISIMULCAMPP {

    @XmlElement(name = "BSCHL")
    protected String bschl;
    @XmlElement(name = "HKONT")
    protected String hkont;
    @XmlElement(name = "WRBTR")
    protected String wrbtr;
    @XmlElement(name = "SGTXT")
    protected String sgtxt;

    /**
     * Gets the value of the bschl property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBSCHL() {
        return bschl;
    }

    /**
     * Sets the value of the bschl property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBSCHL(String value) {
        this.bschl = value;
    }

    /**
     * Gets the value of the hkont property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHKONT() {
        return hkont;
    }

    /**
     * Sets the value of the hkont property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHKONT(String value) {
        this.hkont = value;
    }

    /**
     * Gets the value of the wrbtr property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getWRBTR() {
        return wrbtr;
    }

    /**
     * Sets the value of the wrbtr property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setWRBTR(String value) {
        this.wrbtr = value;
    }

    /**
     * Gets the value of the sgtxt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSGTXT() {
        return sgtxt;
    }

    /**
     * Sets the value of the sgtxt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSGTXT(String value) {
        this.sgtxt = value;
    }

}
