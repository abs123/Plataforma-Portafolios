package mx.org.infonavit.fanvit.sndsimulapoliza6_0.wsdl;

import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;
 

public class DTSSimulaPoliza  {
@JsonProperty("tcabecera")	
protected TCabeceraWrapper tcabecera; 

@JsonProperty("tposiciones")
protected TDetalleWrapper tposiciones;





// Getters y Setters
public TCabeceraWrapper getTcabecera() {
    return tcabecera;
}

public void setTcabecera(TCabeceraWrapper tcabecera) {
    this.tcabecera = tcabecera;
}

public TDetalleWrapper getTposiciones() {
    return tposiciones;
}

public void setTposiciones(TDetalleWrapper tposiciones) {
    this.tposiciones = tposiciones;
}

// Wrappers y clases internas

public static class TCabeceraWrapper {
	 @JsonProperty("item")
	private List<TCABECERA> item = new ArrayList<>();

    public List<TCABECERA> getItem() {
        if (item == null) {
            item = new ArrayList<>();
        }
        return item;
    }

    public void setItem(List<TCABECERA> item) {
        this.item = item;
    }
}

public static class TDetalleWrapper {
 
	 @JsonProperty("item")
     private List<TDETALLE> item = new ArrayList<>();

    public List<TDETALLE> getItem() {
        if (item == null) {
            item = new ArrayList<>();
        }
        return item;
    }

    public void setItem(List<TDETALLE> item) {
        this.item = item;
    }
}

public static class TCABECERA {
    
    protected String budat;
   
    protected String bl;
    
    protected String bukr;
    
    protected String bldat;
    
    protected String mo;
    
    protected String waer;
    
    protected String xblnr;
   
    protected String bktxt;
    
    
 // Getters y Setters

	public String getBudat() {
		return budat;
	}

	public void setBudat(String budat) {
		this.budat = budat;
	}

	public String getBl() {
		return bl;
	}

	public void setBl(String bl) {
		this.bl = bl;
	}

	public String getBukr() {
		return bukr;
	}

	public void setBukr(String bukr) {
		this.bukr = bukr;
	}

	public String getBldat() {
		return bldat;
	}

	public void setBldat(String bldat) {
		this.bldat = bldat;
	}

	public String getMo() {
		return mo;
	}

	public void setMo(String mo) {
		this.mo = mo;
	}

	public String getWaer() {
		return waer;
	}

	public void setWaer(String waer) {
		this.waer = waer;
	}

	public String getXblnr() {
		return xblnr;
	}

	public void setXblnr(String xblnr) {
		this.xblnr = xblnr;
	}

	public String getBktxt() {
		return bktxt;
	}

	public void setBktxt(String bktxt) {
		this.bktxt = bktxt;
	}
    
     

    
     
}

public static class TDETALLE {
    
    protected String bschl;
    
    protected String hkont;
   
    protected String wrbtr;
    
    protected String sgtxt;

    // Getters y Setters
    public String getBschl() { return bschl; }
    public void setBschl(String bschl) { this.bschl = bschl; }
    public String getHkont() { return hkont; }
    public void setHkont(String hkont) { this.hkont = hkont; }
    public String getWrbtr() { return wrbtr; }
    public void setWrbtr(String wrbtr) { this.wrbtr = wrbtr; }
    public String getSgtxt() { return sgtxt; }
    public void setSgtxt(String sgtxt) { this.sgtxt = sgtxt; }
}


}
