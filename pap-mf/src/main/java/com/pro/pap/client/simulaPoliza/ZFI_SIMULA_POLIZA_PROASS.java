/**
 * ZFI_SIMULA_POLIZA_PROASS.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.pro.pap.client.simulaPoliza;

public class ZFI_SIMULA_POLIZA_PROASS  implements java.io.Serializable {
    private com.pro.pap.client.simulaPoliza.ZFI_SIMUL_CAMPC[] t_CABECERA;

    private com.pro.pap.client.simulaPoliza.ZBAPIRET2[] t_MENSAJES;

    private com.pro.pap.client.simulaPoliza.ZFI_SIMUL_CAMPP[] t_POSICIONES;

    public ZFI_SIMULA_POLIZA_PROASS() {
    }

    public ZFI_SIMULA_POLIZA_PROASS(
           com.pro.pap.client.simulaPoliza.ZFI_SIMUL_CAMPC[] t_CABECERA,
           com.pro.pap.client.simulaPoliza.ZBAPIRET2[] t_MENSAJES,
           com.pro.pap.client.simulaPoliza.ZFI_SIMUL_CAMPP[] t_POSICIONES) {
           this.t_CABECERA = t_CABECERA;
           this.t_MENSAJES = t_MENSAJES;
           this.t_POSICIONES = t_POSICIONES;
    }


    /**
     * Gets the t_CABECERA value for this ZFI_SIMULA_POLIZA_PROASS.
     * 
     * @return t_CABECERA
     */
    public com.pro.pap.client.simulaPoliza.ZFI_SIMUL_CAMPC[] getT_CABECERA() {
        return t_CABECERA;
    }


    /**
     * Sets the t_CABECERA value for this ZFI_SIMULA_POLIZA_PROASS.
     * 
     * @param t_CABECERA
     */
    public void setT_CABECERA(com.pro.pap.client.simulaPoliza.ZFI_SIMUL_CAMPC[] t_CABECERA) {
        this.t_CABECERA = t_CABECERA;
    }


    /**
     * Gets the t_MENSAJES value for this ZFI_SIMULA_POLIZA_PROASS.
     * 
     * @return t_MENSAJES
     */
    public com.pro.pap.client.simulaPoliza.ZBAPIRET2[] getT_MENSAJES() {
        return t_MENSAJES;
    }


    /**
     * Sets the t_MENSAJES value for this ZFI_SIMULA_POLIZA_PROASS.
     * 
     * @param t_MENSAJES
     */
    public void setT_MENSAJES(com.pro.pap.client.simulaPoliza.ZBAPIRET2[] t_MENSAJES) {
        this.t_MENSAJES = t_MENSAJES;
    }


    /**
     * Gets the t_POSICIONES value for this ZFI_SIMULA_POLIZA_PROASS.
     * 
     * @return t_POSICIONES
     */
    public com.pro.pap.client.simulaPoliza.ZFI_SIMUL_CAMPP[] getT_POSICIONES() {
        return t_POSICIONES;
    }


    /**
     * Sets the t_POSICIONES value for this ZFI_SIMULA_POLIZA_PROASS.
     * 
     * @param t_POSICIONES
     */
    public void setT_POSICIONES(com.pro.pap.client.simulaPoliza.ZFI_SIMUL_CAMPP[] t_POSICIONES) {
        this.t_POSICIONES = t_POSICIONES;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ZFI_SIMULA_POLIZA_PROASS)) return false;
        ZFI_SIMULA_POLIZA_PROASS other = (ZFI_SIMULA_POLIZA_PROASS) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.t_CABECERA==null && other.getT_CABECERA()==null) || 
             (this.t_CABECERA!=null &&
              java.util.Arrays.equals(this.t_CABECERA, other.getT_CABECERA()))) &&
            ((this.t_MENSAJES==null && other.getT_MENSAJES()==null) || 
             (this.t_MENSAJES!=null &&
              java.util.Arrays.equals(this.t_MENSAJES, other.getT_MENSAJES()))) &&
            ((this.t_POSICIONES==null && other.getT_POSICIONES()==null) || 
             (this.t_POSICIONES!=null &&
              java.util.Arrays.equals(this.t_POSICIONES, other.getT_POSICIONES())));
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
        if (getT_CABECERA() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getT_CABECERA());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getT_CABECERA(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getT_MENSAJES() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getT_MENSAJES());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getT_MENSAJES(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getT_POSICIONES() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getT_POSICIONES());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getT_POSICIONES(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ZFI_SIMULA_POLIZA_PROASS.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:sap-com:document:sap:rfc:functions", ">ZFI_SIMULA_POLIZA_PROASS"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("t_CABECERA");
        elemField.setXmlName(new javax.xml.namespace.QName("", "T_CABECERA"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:sap-com:document:sap:rfc:functions", "ZFI_SIMUL_CAMPC"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("", "item"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("t_MENSAJES");
        elemField.setXmlName(new javax.xml.namespace.QName("", "T_MENSAJES"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:sap-com:document:sap:rfc:functions", "ZBAPIRET2"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("", "item"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("t_POSICIONES");
        elemField.setXmlName(new javax.xml.namespace.QName("", "T_POSICIONES"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:sap-com:document:sap:rfc:functions", "ZFI_SIMUL_CAMPP"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("", "item"));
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
