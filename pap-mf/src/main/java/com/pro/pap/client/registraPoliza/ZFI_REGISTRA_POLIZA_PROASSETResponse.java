/**
 * ZFI_REGISTRA_POLIZA_PROASSETResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.pro.pap.client.registraPoliza;

public class ZFI_REGISTRA_POLIZA_PROASSETResponse implements java.io.Serializable {
	private java.lang.String e_CODRET;

	private java.lang.String e_MSGV1;

	private com.pro.pap.client.registraPoliza.ZST_PROASSET[] ZST_PROASSET;

	public ZFI_REGISTRA_POLIZA_PROASSETResponse() {
	}

	public ZFI_REGISTRA_POLIZA_PROASSETResponse(java.lang.String e_CODRET, java.lang.String e_MSGV1,
			com.pro.pap.client.registraPoliza.ZST_PROASSET[] ZST_PROASSET) {
		this.e_CODRET = e_CODRET;
		this.e_MSGV1 = e_MSGV1;
		this.ZST_PROASSET = ZST_PROASSET;
	}

	/**
	 * Gets the e_CODRET value for this ZFI_REGISTRA_POLIZA_PROASSETResponse.
	 * 
	 * @return e_CODRET
	 */
	public java.lang.String getE_CODRET() {
		return e_CODRET;
	}

	/**
	 * Sets the e_CODRET value for this ZFI_REGISTRA_POLIZA_PROASSETResponse.
	 * 
	 * @param e_CODRET
	 */
	public void setE_CODRET(java.lang.String e_CODRET) {
		this.e_CODRET = e_CODRET;
	}

	/**
	 * Gets the e_MSGV1 value for this ZFI_REGISTRA_POLIZA_PROASSETResponse.
	 * 
	 * @return e_MSGV1
	 */
	public java.lang.String getE_MSGV1() {
		return e_MSGV1;
	}

	/**
	 * Sets the e_MSGV1 value for this ZFI_REGISTRA_POLIZA_PROASSETResponse.
	 * 
	 * @param e_MSGV1
	 */
	public void setE_MSGV1(java.lang.String e_MSGV1) {
		this.e_MSGV1 = e_MSGV1;
	}

	/**
	 * Gets the ZST_PROASSET value for this ZFI_REGISTRA_POLIZA_PROASSETResponse.
	 * 
	 * @return ZST_PROASSET
	 */
	public com.pro.pap.client.registraPoliza.ZST_PROASSET[] getZST_PROASSET() {
		return ZST_PROASSET;
	}

	/**
	 * Sets the ZST_PROASSET value for this ZFI_REGISTRA_POLIZA_PROASSETResponse.
	 * 
	 * @param ZST_PROASSET
	 */
	public void setZST_PROASSET(com.pro.pap.client.registraPoliza.ZST_PROASSET[] ZST_PROASSET) {
		this.ZST_PROASSET = ZST_PROASSET;
	}

	private java.lang.Object __equalsCalc = null;

	public synchronized boolean equals(java.lang.Object obj) {
		if (!(obj instanceof ZFI_REGISTRA_POLIZA_PROASSETResponse))
			return false;
		ZFI_REGISTRA_POLIZA_PROASSETResponse other = (ZFI_REGISTRA_POLIZA_PROASSETResponse) obj;
		if (obj == null)
			return false;
		if (this == obj)
			return true;
		if (__equalsCalc != null) {
			return (__equalsCalc == obj);
		}
		__equalsCalc = obj;
		boolean _equals;
		_equals = true
				&& ((this.e_CODRET == null && other.getE_CODRET() == null)
						|| (this.e_CODRET != null && this.e_CODRET.equals(other.getE_CODRET())))
				&& ((this.e_MSGV1 == null && other.getE_MSGV1() == null)
						|| (this.e_MSGV1 != null && this.e_MSGV1.equals(other.getE_MSGV1())))
				&& ((this.ZST_PROASSET == null && other.getZST_PROASSET() == null) || (this.ZST_PROASSET != null
						&& java.util.Arrays.equals(this.ZST_PROASSET, other.getZST_PROASSET())));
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
		if (getE_CODRET() != null) {
			_hashCode += getE_CODRET().hashCode();
		}
		if (getE_MSGV1() != null) {
			_hashCode += getE_MSGV1().hashCode();
		}
		if (getZST_PROASSET() != null) {
			for (int i = 0; i < java.lang.reflect.Array.getLength(getZST_PROASSET()); i++) {
				java.lang.Object obj = java.lang.reflect.Array.get(getZST_PROASSET(), i);
				if (obj != null && !obj.getClass().isArray()) {
					_hashCode += obj.hashCode();
				}
			}
		}
		__hashCodeCalc = false;
		return _hashCode;
	}

	// Type metadata
	private static org.apache.axis.description.TypeDesc typeDesc = new org.apache.axis.description.TypeDesc(
			ZFI_REGISTRA_POLIZA_PROASSETResponse.class, true);

	static {
		typeDesc.setXmlType(new javax.xml.namespace.QName("urn:sap-com:document:sap:rfc:functions",
				">ZFI_REGISTRA_POLIZA_PROASSET.Response"));
		org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
		elemField.setFieldName("e_CODRET");
		elemField.setXmlName(new javax.xml.namespace.QName("", "E_CODRET"));
		elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
		elemField.setMinOccurs(0);
		elemField.setNillable(false);
		typeDesc.addFieldDesc(elemField);
		elemField = new org.apache.axis.description.ElementDesc();
		elemField.setFieldName("e_MSGV1");
		elemField.setXmlName(new javax.xml.namespace.QName("", "E_MSGV1"));
		elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
		elemField.setMinOccurs(0);
		elemField.setNillable(false);
		typeDesc.addFieldDesc(elemField);
		elemField = new org.apache.axis.description.ElementDesc();
		elemField.setFieldName("ZST_PROASSET");
		elemField.setXmlName(new javax.xml.namespace.QName("", "ZST_PROASSET"));
		elemField.setXmlType(new javax.xml.namespace.QName("urn:sap-com:document:sap:rfc:functions", "ZST_PROASSET"));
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
	public static org.apache.axis.encoding.Serializer getSerializer(java.lang.String mechType,
			java.lang.Class _javaType, javax.xml.namespace.QName _xmlType) {
		return new org.apache.axis.encoding.ser.BeanSerializer(_javaType, _xmlType, typeDesc);
	}

	/**
	 * Get Custom Deserializer
	 */
	public static org.apache.axis.encoding.Deserializer getDeserializer(java.lang.String mechType,
			java.lang.Class _javaType, javax.xml.namespace.QName _xmlType) {
		return new org.apache.axis.encoding.ser.BeanDeserializer(_javaType, _xmlType, typeDesc);
	}

}
