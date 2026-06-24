/**
 * ZFI_SIMUL_CAMPP.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.pro.pap.client.simulaPoliza;

public class ZFI_SIMUL_CAMPP  implements java.io.Serializable {
    private java.lang.String BSCHL;

    private java.lang.String HKONT;

    private java.lang.String WRBTR;

    private java.lang.String SGTXT;

    public ZFI_SIMUL_CAMPP() {
    }

    public ZFI_SIMUL_CAMPP(
           java.lang.String BSCHL,
           java.lang.String HKONT,
           java.lang.String WRBTR,
           java.lang.String SGTXT) {
           this.BSCHL = BSCHL;
           this.HKONT = HKONT;
           this.WRBTR = WRBTR;
           this.SGTXT = SGTXT;
    }


    /**
     * Gets the BSCHL value for this ZFI_SIMUL_CAMPP.
     * 
     * @return BSCHL
     */
    public java.lang.String getBSCHL() {
        return BSCHL;
    }


    /**
     * Sets the BSCHL value for this ZFI_SIMUL_CAMPP.
     * 
     * @param BSCHL
     */
    public void setBSCHL(java.lang.String BSCHL) {
        this.BSCHL = BSCHL;
    }


    /**
     * Gets the HKONT value for this ZFI_SIMUL_CAMPP.
     * 
     * @return HKONT
     */
    public java.lang.String getHKONT() {
        return HKONT;
    }


    /**
     * Sets the HKONT value for this ZFI_SIMUL_CAMPP.
     * 
     * @param HKONT
     */
    public void setHKONT(java.lang.String HKONT) {
        this.HKONT = HKONT;
    }


    /**
     * Gets the WRBTR value for this ZFI_SIMUL_CAMPP.
     * 
     * @return WRBTR
     */
    public java.lang.String getWRBTR() {
        return WRBTR;
    }


    /**
     * Sets the WRBTR value for this ZFI_SIMUL_CAMPP.
     * 
     * @param WRBTR
     */
    public void setWRBTR(java.lang.String WRBTR) {
        this.WRBTR = WRBTR;
    }


    /**
     * Gets the SGTXT value for this ZFI_SIMUL_CAMPP.
     * 
     * @return SGTXT
     */
    public java.lang.String getSGTXT() {
        return SGTXT;
    }


    /**
     * Sets the SGTXT value for this ZFI_SIMUL_CAMPP.
     * 
     * @param SGTXT
     */
    public void setSGTXT(java.lang.String SGTXT) {
        this.SGTXT = SGTXT;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ZFI_SIMUL_CAMPP)) return false;
        ZFI_SIMUL_CAMPP other = (ZFI_SIMUL_CAMPP) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.BSCHL==null && other.getBSCHL()==null) || 
             (this.BSCHL!=null &&
              this.BSCHL.equals(other.getBSCHL()))) &&
            ((this.HKONT==null && other.getHKONT()==null) || 
             (this.HKONT!=null &&
              this.HKONT.equals(other.getHKONT()))) &&
            ((this.WRBTR==null && other.getWRBTR()==null) || 
             (this.WRBTR!=null &&
              this.WRBTR.equals(other.getWRBTR()))) &&
            ((this.SGTXT==null && other.getSGTXT()==null) || 
             (this.SGTXT!=null &&
              this.SGTXT.equals(other.getSGTXT())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = 1;
        if (getBSCHL() != null) {
            _hashCode += getBSCHL().hashCode();
        }
        if (getHKONT() != null) {
            _hashCode += getHKONT().hashCode();
        }
        if (getWRBTR() != null) {
            _hashCode += getWRBTR().hashCode();
        }
        if (getSGTXT() != null) {
            _hashCode += getSGTXT().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ZFI_SIMUL_CAMPP.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:sap-com:document:sap:rfc:functions", "ZFI_SIMUL_CAMPP"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("BSCHL");
        elemField.setXmlName(new javax.xml.namespace.QName("", "BSCHL"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("HKONT");
        elemField.setXmlName(new javax.xml.namespace.QName("", "HKONT"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("WRBTR");
        elemField.setXmlName(new javax.xml.namespace.QName("", "WRBTR"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("SGTXT");
        elemField.setXmlName(new javax.xml.namespace.QName("", "SGTXT"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
    }

    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

    /**
     * Get Custom Serializer
     */
    public static org.apache.axis.encoding.Serializer getSerializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanSerializer(
            _javaType, _xmlType, typeDesc);
    }

    /**
     * Get Custom Deserializer
     */
    public static org.apache.axis.encoding.Deserializer getDeserializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanDeserializer(
            _javaType, _xmlType, typeDesc);
    }

}
