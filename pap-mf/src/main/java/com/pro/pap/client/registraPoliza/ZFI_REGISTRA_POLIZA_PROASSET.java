/**
 * ZFI_REGISTRA_POLIZA_PROASSET.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.pro.pap.client.registraPoliza;

public class ZFI_REGISTRA_POLIZA_PROASSET implements java.io.Serializable {
	private java.lang.String i_B64DATA;

	private java.lang.String i_TCABEC;

	private com.pro.pap.client.registraPoliza.ZST_PROASSET[] ZST_PROASSET;

	public ZFI_REGISTRA_POLIZA_PROASSET() {
	}

	public ZFI_REGISTRA_POLIZA_PROASSET(java.lang.String i_B64DATA, java.lang.String i_TCABEC,
			com.pro.pap.client.registraPoliza.ZST_PROASSET[] ZST_PROASSET) {
		this.i_B64DATA = i_B64DATA;
		this.i_TCABEC = i_TCABEC;
		this.ZST_PROASSET = ZST_PROASSET;
	}

	/**
	 * Gets the i_B64DATA value for this ZFI_REGISTRA_POLIZA_PROASSET.
	 * 
	 * @return i_B64DATA
	 */
	public java.lang.String getI_B64DATA() {
		return i_B64DATA;
	}

	/**
	 * Sets the i_B64DATA value for this ZFI_REGISTRA_POLIZA_PROASSET.
	 * 
	 * @param i_B64DATA
	 */
	public void setI_B64DATA(java.lang.String i_B64DATA) {
		this.i_B64DATA = i_B64DATA;
	}

	/**
	 * Gets the i_TCABEC value for this ZFI_REGISTRA_POLIZA_PROASSET.
	 * 
	 * @return i_TCABEC
	 */
	public java.lang.String getI_TCABEC() {
		return i_TCABEC;
	}

	/**
	 * Sets the i_TCABEC value for this ZFI_REGISTRA_POLIZA_PROASSET.
	 * 
	 * @param i_TCABEC
	 */
	public void setI_TCABEC(java.lang.String i_TCABEC) {
		this.i_TCABEC = i_TCABEC;
	}

	/**
	 * Gets the ZST_PROASSET value for this ZFI_REGISTRA_POLIZA_PROASSET.
	 * 
	 * @return ZST_PROASSET
	 */
	public com.pro.pap.client.registraPoliza.ZST_PROASSET[] getZST_PROASSET() {
		return ZST_PROASSET;
	}

	/**
	 * Sets the ZST_PROASSET value for this ZFI_REGISTRA_POLIZA_PROASSET.
	 * 
	 * @param ZST_PROASSET
	 */
	public void setZST_PROASSET(com.pro.pap.client.registraPoliza.ZST_PROASSET[] ZST_PROASSET) {
		this.ZST_PROASSET = ZST_PROASSET;
	}

	private java.lang.Object __equalsCalc = null;

	public synchronized boolean equals(java.lang.Object obj) {
		if (!(obj instanceof ZFI_REGISTRA_POLIZA_PROASSET))
			return false;
		ZFI_REGISTRA_POLIZA_PROASSET other = (ZFI_REGISTRA_POLIZA_PROASSET) obj;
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
				&& ((this.i_B64DATA == null && other.getI_B64DATA() == null)
						|| (this.i_B64DATA != null && this.i_B64DATA.equals(other.getI_B64DATA())))
				&& ((this.i_TCABEC == null && other.getI_TCABEC() == null)
						|| (this.i_TCABEC != null && this.i_TCABEC.equals(other.getI_TCABEC())))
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
		if (getI_B64DATA() != null) {
			_hashCode += getI_B64DATA().hashCode();
		}
		if (getI_TCABEC() != null) {
			_hashCode += getI_TCABEC().hashCode();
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
			ZFI_REGISTRA_POLIZA_PROASSET.class, true);

	static {
		typeDesc.setXmlType(new javax.xml.namespace.QName("urn:sap-com:document:sap:rfc:functions",
				">ZFI_REGISTRA_POLIZA_PROASSET"));
		org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
		elemField.setFieldName("i_B64DATA");
		elemField.setXmlName(new javax.xml.namespace.QName("", "I_B64DATA"));
		elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
		elemField.setMinOccurs(0);
		elemField.setNillable(false);
		typeDesc.addFieldDesc(elemField);
		elemField = new org.apache.axis.description.ElementDesc();
		elemField.setFieldName("i_TCABEC");
		elemField.setXmlName(new javax.xml.namespace.QName("", "I_TCABEC"));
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
