/**
 * ZFI_SIMULA_POLIZA_PROASSResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.pro.pap.client.simulaPoliza;

public class ZFI_SIMULA_POLIZA_PROASSResponse  implements java.io.Serializable {
    private java.lang.String e_MENSAJE;

    private java.lang.String e_POLIZA;

    private java.lang.String e_RETORNO;

    private com.pro.pap.client.simulaPoliza.ZFI_SIMUL_CAMPC[] t_CABECERA;

    private functions.rfc.sap.document.sap_com.ZBAPIRET2[] t_MENSAJES;

    private com.pro.pap.client.simulaPoliza.ZFI_SIMUL_CAMPP[] t_POSICIONES;

    public ZFI_SIMULA_POLIZA_PROASSResponse() {
    }

    public ZFI_SIMULA_POLIZA_PROASSResponse(
           java.lang.String e_MENSAJE,
           java.lang.String e_POLIZA,
           java.lang.String e_RETORNO,
           com.pro.pap.client.simulaPoliza.ZFI_SIMUL_CAMPC[] t_CABECERA,
           functions.rfc.sap.document.sap_com.ZBAPIRET2[] t_MENSAJES,
           com.pro.pap.client.simulaPoliza.ZFI_SIMUL_CAMPP[] t_POSICIONES) {
           this.e_MENSAJE = e_MENSAJE;
           this.e_POLIZA = e_POLIZA;
           this.e_RETORNO = e_RETORNO;
           this.t_CABECERA = t_CABECERA;
           this.t_MENSAJES = t_MENSAJES;
           this.t_POSICIONES = t_POSICIONES;
    }


    /**
     * Gets the e_MENSAJE value for this ZFI_SIMULA_POLIZA_PROASSResponse.
     * 
     * @return e_MENSAJE
     */
    public java.lang.String getE_MENSAJE() {
        return e_MENSAJE;
    }


    /**
     * Sets the e_MENSAJE value for this ZFI_SIMULA_POLIZA_PROASSResponse.
     * 
     * @param e_MENSAJE
     */
    public void setE_MENSAJE(java.lang.String e_MENSAJE) {
        this.e_MENSAJE = e_MENSAJE;
    }


    /**
     * Gets the e_POLIZA value for this ZFI_SIMULA_POLIZA_PROASSResponse.
     * 
     * @return e_POLIZA
     */
    public java.lang.String getE_POLIZA() {
        return e_POLIZA;
    }


    /**
     * Sets the e_POLIZA value for this ZFI_SIMULA_POLIZA_PROASSResponse.
     * 
     * @param e_POLIZA
     */
    public void setE_POLIZA(java.lang.String e_POLIZA) {
        this.e_POLIZA = e_POLIZA;
    }


    /**
     * Gets the e_RETORNO value for this ZFI_SIMULA_POLIZA_PROASSResponse.
     * 
     * @return e_RETORNO
     */
    public java.lang.String getE_RETORNO() {
        return e_RETORNO;
    }


    /**
     * Sets the e_RETORNO value for this ZFI_SIMULA_POLIZA_PROASSResponse.
     * 
     * @param e_RETORNO
     */
    public void setE_RETORNO(java.lang.String e_RETORNO) {
        this.e_RETORNO = e_RETORNO;
    }


    /**
     * Gets the t_CABECERA value for this ZFI_SIMULA_POLIZA_PROASSResponse.
     * 
     * @return t_CABECERA
     */
    public com.pro.pap.client.simulaPoliza.ZFI_SIMUL_CAMPC[] getT_CABECERA() {
        return t_CABECERA;
    }


    /**
     * Sets the t_CABECERA value for this ZFI_SIMULA_POLIZA_PROASSResponse.
     * 
     * @param t_CABECERA
     */
    public void setT_CABECERA(com.pro.pap.client.simulaPoliza.ZFI_SIMUL_CAMPC[] t_CABECERA) {
        this.t_CABECERA = t_CABECERA;
    }


    /**
     * Gets the t_MENSAJES value for this ZFI_SIMULA_POLIZA_PROASSResponse.
     * 
     * @return t_MENSAJES
     */
    public functions.rfc.sap.document.sap_com.ZBAPIRET2[] getT_MENSAJES() {
        return t_MENSAJES;
    }


    /**
     * Sets the t_MENSAJES value for this ZFI_SIMULA_POLIZA_PROASSResponse.
     * 
     * @param t_MENSAJES
     */
    public void setT_MENSAJES(functions.rfc.sap.document.sap_com.ZBAPIRET2[] t_MENSAJES) {
        this.t_MENSAJES = t_MENSAJES;
    }


    /**
     * Gets the t_POSICIONES value for this ZFI_SIMULA_POLIZA_PROASSResponse.
     * 
     * @return t_POSICIONES
     */
    public com.pro.pap.client.simulaPoliza.ZFI_SIMUL_CAMPP[] getT_POSICIONES() {
        return t_POSICIONES;
    }


    /**
     * Sets the t_POSICIONES value for this ZFI_SIMULA_POLIZA_PROASSResponse.
     * 
     * @param t_POSICIONES
     */
    public void setT_POSICIONES(com.pro.pap.client.simulaPoliza.ZFI_SIMUL_CAMPP[] t_POSICIONES) {
        this.t_POSICIONES = t_POSICIONES;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ZFI_SIMULA_POLIZA_PROASSResponse)) return false;
        ZFI_SIMULA_POLIZA_PROASSResponse other = (ZFI_SIMULA_POLIZA_PROASSResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.e_MENSAJE==null && other.getE_MENSAJE()==null) || 
             (this.e_MENSAJE!=null &&
              this.e_MENSAJE.equals(other.getE_MENSAJE()))) &&
            ((this.e_POLIZA==null && other.getE_POLIZA()==null) || 
             (this.e_POLIZA!=null &&
              this.e_POLIZA.equals(other.getE_POLIZA()))) &&
            ((this.e_RETORNO==null && other.getE_RETORNO()==null) || 
             (this.e_RETORNO!=null &&
              this.e_RETORNO.equals(other.getE_RETORNO()))) &&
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
        if (getE_MENSAJE() != null) {
            _hashCode += getE_MENSAJE().hashCode();
        }
        if (getE_POLIZA() != null) {
            _hashCode += getE_POLIZA().hashCode();
        }
        if (getE_RETORNO() != null) {
            _hashCode += getE_RETORNO().hashCode();
        }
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
        new org.apache.axis.description.TypeDesc(ZFI_SIMULA_POLIZA_PROASSResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:sap-com:document:sap:rfc:functions", ">ZFI_SIMULA_POLIZA_PROASS.Response"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("e_MENSAJE");
        elemField.setXmlName(new javax.xml.namespace.QName("", "E_MENSAJE"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("e_POLIZA");
        elemField.setXmlName(new javax.xml.namespace.QName("", "E_POLIZA"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("e_RETORNO");
        elemField.setXmlName(new javax.xml.namespace.QName("", "E_RETORNO"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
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
