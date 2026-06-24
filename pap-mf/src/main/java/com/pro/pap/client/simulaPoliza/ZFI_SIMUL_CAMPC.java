/**
 * ZFI_SIMUL_CAMPC.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.pro.pap.client.simulaPoliza;

public class ZFI_SIMUL_CAMPC  implements java.io.Serializable {
    private java.lang.String BUDAT;

    private java.lang.String BLART;

    private java.lang.String BUKRS;

    private java.lang.String BLDAT;

    private java.lang.String MONAT;

    private java.lang.String WAERS;

    private java.lang.String XBLNR;

    private java.lang.String BKTXT;

    public ZFI_SIMUL_CAMPC() {
    }

    public ZFI_SIMUL_CAMPC(
           java.lang.String BUDAT,
           java.lang.String BLART,
           java.lang.String BUKRS,
           java.lang.String BLDAT,
           java.lang.String MONAT,
           java.lang.String WAERS,
           java.lang.String XBLNR,
           java.lang.String BKTXT) {
           this.BUDAT = BUDAT;
           this.BLART = BLART;
           this.BUKRS = BUKRS;
           this.BLDAT = BLDAT;
           this.MONAT = MONAT;
           this.WAERS = WAERS;
           this.XBLNR = XBLNR;
           this.BKTXT = BKTXT;
    }


    /**
     * Gets the BUDAT value for this ZFI_SIMUL_CAMPC.
     * 
     * @return BUDAT
     */
    public java.lang.String getBUDAT() {
        return BUDAT;
    }


    /**
     * Sets the BUDAT value for this ZFI_SIMUL_CAMPC.
     * 
     * @param BUDAT
     */
    public void setBUDAT(java.lang.String BUDAT) {
        this.BUDAT = BUDAT;
    }


    /**
     * Gets the BLART value for this ZFI_SIMUL_CAMPC.
     * 
     * @return BLART
     */
    public java.lang.String getBLART() {
        return BLART;
    }


    /**
     * Sets the BLART value for this ZFI_SIMUL_CAMPC.
     * 
     * @param BLART
     */
    public void setBLART(java.lang.String BLART) {
        this.BLART = BLART;
    }


    /**
     * Gets the BUKRS value for this ZFI_SIMUL_CAMPC.
     * 
     * @return BUKRS
     */
    public java.lang.String getBUKRS() {
        return BUKRS;
    }


    /**
     * Sets the BUKRS value for this ZFI_SIMUL_CAMPC.
     * 
     * @param BUKRS
     */
    public void setBUKRS(java.lang.String BUKRS) {
        this.BUKRS = BUKRS;
    }


    /**
     * Gets the BLDAT value for this ZFI_SIMUL_CAMPC.
     * 
     * @return BLDAT
     */
    public java.lang.String getBLDAT() {
        return BLDAT;
    }


    /**
     * Sets the BLDAT value for this ZFI_SIMUL_CAMPC.
     * 
     * @param BLDAT
     */
    public void setBLDAT(java.lang.String BLDAT) {
        this.BLDAT = BLDAT;
    }


    /**
     * Gets the MONAT value for this ZFI_SIMUL_CAMPC.
     * 
     * @return MONAT
     */
    public java.lang.String getMONAT() {
        return MONAT;
    }


    /**
     * Sets the MONAT value for this ZFI_SIMUL_CAMPC.
     * 
     * @param MONAT
     */
    public void setMONAT(java.lang.String MONAT) {
        this.MONAT = MONAT;
    }


    /**
     * Gets the WAERS value for this ZFI_SIMUL_CAMPC.
     * 
     * @return WAERS
     */
    public java.lang.String getWAERS() {
        return WAERS;
    }


    /**
     * Sets the WAERS value for this ZFI_SIMUL_CAMPC.
     * 
     * @param WAERS
     */
    public void setWAERS(java.lang.String WAERS) {
        this.WAERS = WAERS;
    }


    /**
     * Gets the XBLNR value for this ZFI_SIMUL_CAMPC.
     * 
     * @return XBLNR
     */
    public java.lang.String getXBLNR() {
        return XBLNR;
    }


    /**
     * Sets the XBLNR value for this ZFI_SIMUL_CAMPC.
     * 
     * @param XBLNR
     */
    public void setXBLNR(java.lang.String XBLNR) {
        this.XBLNR = XBLNR;
    }


    /**
     * Gets the BKTXT value for this ZFI_SIMUL_CAMPC.
     * 
     * @return BKTXT
     */
    public java.lang.String getBKTXT() {
        return BKTXT;
    }


    /**
     * Sets the BKTXT value for this ZFI_SIMUL_CAMPC.
     * 
     * @param BKTXT
     */
    public void setBKTXT(java.lang.String BKTXT) {
        this.BKTXT = BKTXT;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ZFI_SIMUL_CAMPC)) return false;
        ZFI_SIMUL_CAMPC other = (ZFI_SIMUL_CAMPC) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.BUDAT==null && other.getBUDAT()==null) || 
             (this.BUDAT!=null &&
              this.BUDAT.equals(other.getBUDAT()))) &&
            ((this.BLART==null && other.getBLART()==null) || 
             (this.BLART!=null &&
              this.BLART.equals(other.getBLART()))) &&
            ((this.BUKRS==null && other.getBUKRS()==null) || 
             (this.BUKRS!=null &&
              this.BUKRS.equals(other.getBUKRS()))) &&
            ((this.BLDAT==null && other.getBLDAT()==null) || 
             (this.BLDAT!=null &&
              this.BLDAT.equals(other.getBLDAT()))) &&
            ((this.MONAT==null && other.getMONAT()==null) || 
             (this.MONAT!=null &&
              this.MONAT.equals(other.getMONAT()))) &&
            ((this.WAERS==null && other.getWAERS()==null) || 
             (this.WAERS!=null &&
              this.WAERS.equals(other.getWAERS()))) &&
            ((this.XBLNR==null && other.getXBLNR()==null) || 
             (this.XBLNR!=null &&
              this.XBLNR.equals(other.getXBLNR()))) &&
            ((this.BKTXT==null && other.getBKTXT()==null) || 
             (this.BKTXT!=null &&
              this.BKTXT.equals(other.getBKTXT())));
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
        if (getBUDAT() != null) {
            _hashCode += getBUDAT().hashCode();
        }
        if (getBLART() != null) {
            _hashCode += getBLART().hashCode();
        }
        if (getBUKRS() != null) {
            _hashCode += getBUKRS().hashCode();
        }
        if (getBLDAT() != null) {
            _hashCode += getBLDAT().hashCode();
        }
        if (getMONAT() != null) {
            _hashCode += getMONAT().hashCode();
        }
        if (getWAERS() != null) {
            _hashCode += getWAERS().hashCode();
        }
        if (getXBLNR() != null) {
            _hashCode += getXBLNR().hashCode();
        }
        if (getBKTXT() != null) {
            _hashCode += getBKTXT().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ZFI_SIMUL_CAMPC.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:sap-com:document:sap:rfc:functions", "ZFI_SIMUL_CAMPC"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("BUDAT");
        elemField.setXmlName(new javax.xml.namespace.QName("", "BUDAT"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("BLART");
        elemField.setXmlName(new javax.xml.namespace.QName("", "BLART"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("BUKRS");
        elemField.setXmlName(new javax.xml.namespace.QName("", "BUKRS"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("BLDAT");
        elemField.setXmlName(new javax.xml.namespace.QName("", "BLDAT"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("MONAT");
        elemField.setXmlName(new javax.xml.namespace.QName("", "MONAT"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("WAERS");
        elemField.setXmlName(new javax.xml.namespace.QName("", "WAERS"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("XBLNR");
        elemField.setXmlName(new javax.xml.namespace.QName("", "XBLNR"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("BKTXT");
        elemField.setXmlName(new javax.xml.namespace.QName("", "BKTXT"));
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
