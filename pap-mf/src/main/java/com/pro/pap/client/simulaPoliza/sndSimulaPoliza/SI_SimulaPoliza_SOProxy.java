package com.pro.pap.client.simulaPoliza.sndSimulaPoliza;

public class SI_SimulaPoliza_SOProxy implements com.pro.pap.client.simulaPoliza.sndSimulaPoliza.SI_SimulaPoliza_SO {
  private String _endpoint = null;
  private com.pro.pap.client.simulaPoliza.sndSimulaPoliza.SI_SimulaPoliza_SO sI_SimulaPoliza_SO = null;
  
  public SI_SimulaPoliza_SOProxy() {
    _initSI_SimulaPoliza_SOProxy();
  }
  
  public SI_SimulaPoliza_SOProxy(String endpoint) {
    _endpoint = endpoint;
    _initSI_SimulaPoliza_SOProxy();
  }
  
  private void _initSI_SimulaPoliza_SOProxy() {
    try {
      sI_SimulaPoliza_SO = (new com.pro.pap.client.simulaPoliza.sndSimulaPoliza.SI_SimulaPoliza_SOServiceLocator()).getHTTPS_Port();
      if (sI_SimulaPoliza_SO != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)sI_SimulaPoliza_SO)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)sI_SimulaPoliza_SO)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (sI_SimulaPoliza_SO != null)
      ((javax.xml.rpc.Stub)sI_SimulaPoliza_SO)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public com.pro.pap.client.simulaPoliza.sndSimulaPoliza.SI_SimulaPoliza_SO getSI_SimulaPoliza_SO() {
    if (sI_SimulaPoliza_SO == null)
      _initSI_SimulaPoliza_SOProxy();
    return sI_SimulaPoliza_SO;
  }
  
  public com.pro.pap.client.simulaPoliza.ZFI_SIMULA_POLIZA_PROASSResponse SI_SimulaPoliza_SO(com.pro.pap.client.simulaPoliza.ZFI_SIMULA_POLIZA_PROASS parameters) throws java.rmi.RemoteException{
    if (sI_SimulaPoliza_SO == null)
      _initSI_SimulaPoliza_SOProxy();
    return sI_SimulaPoliza_SO.SI_SimulaPoliza_SO(parameters);
  }
  
  
}