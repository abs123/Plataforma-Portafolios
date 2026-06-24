/**
 * ZST_PROASSET.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.pro.pap.client.registraPoliza;

public class ZST_PROASSET implements java.io.Serializable {
	/* Reference Document Number */
	private java.lang.String XBLNR;

	private java.lang.String CDET;

	public ZST_PROASSET() {
	}

	public ZST_PROASSET(java.lang.String XBLNR, java.lang.String CDET) {
		this.XBLNR = XBLNR;
		this.CDET = CDET;
	}

	/**
	 * Gets the XBLNR value for this ZST_PROASSET.
	 * 
	 * @return XBLNR * Reference Document Number
	 */
	public java.lang.String getXBLNR() {
		return XBLNR;
	}

	/**
	 * Sets the XBLNR value for this ZST_PROASSET.
	 * 
	 * @param XBLNR * Reference Document Number
	 */
	public void setXBLNR(java.lang.String XBLNR) {
		this.XBLNR = XBLNR;
	}

	/**
	 * Gets the CDET value for this ZST_PROASSET.
	 * 
	 * @return CDET
	 */
	public java.lang.String getCDET() {
		return CDET;
	}

	/**
	 * Sets the CDET value for this ZST_PROASSET.
	 * 
	 * @param CDET
	 */
	public void setCDET(java.lang.String CDET) {
		this.CDET = CDET;
	}

	private java.lang.Object __equalsCalc = null;

	public synchronized boolean equals(java.lang.Object obj) {
		if (!(obj instanceof ZST_PROASSET))
			return false;
		ZST_PROASSET other = (ZST_PROASSET) obj;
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
				&& ((this.XBLNR == null && other.getXBLNR() == null)
						|| (this.XBLNR != null && this.XBLNR.equals(other.getXBLNR())))
				&& ((this.CDET == null && other.getCDET() == null)
						|| (this.CDET != null && this.CDET.equals(other.getCDET())));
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
		if (getXBLNR() != null) {
			_hashCode += getXBLNR().hashCode();
		}
		if (getCDET() != null) {
			_hashCode += getCDET().hashCode();
		}
		__hashCodeCalc = false;
		return _hashCode;
	}

	// Type metadata
	private static org.apache.axis.description.TypeDesc typeDesc = new org.apache.axis.description.TypeDesc(
			ZST_PROASSET.class, true);

	static {
		typeDesc.setXmlType(new javax.xml.namespace.QName("urn:sap-com:document:sap:rfc:functions", "ZST_PROASSET"));
		org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
		elemField.setFieldName("XBLNR");
		elemField.setXmlName(new javax.xml.namespace.QName("", "XBLNR"));
		elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
		elemField.setMinOccurs(0);
		elemField.setNillable(false);
		typeDesc.addFieldDesc(elemField);
		elemField = new org.apache.axis.description.ElementDesc();
		elemField.setFieldName("CDET");
		elemField.setXmlName(new javax.xml.namespace.QName("", "CDET"));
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
