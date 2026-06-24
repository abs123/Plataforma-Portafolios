package com.pro.pap.beans;

import java.util.Comparator;

public class PolizaComparator implements Comparator<PolizaBean>{
	
	@Override
	public int compare(PolizaBean p1, PolizaBean p2) {
		
		int p1MayorI = Integer.parseInt(p1.getMayorI());
		int p1S1 = Integer.parseInt(p1.getS1());
		int p1S2 = Integer.parseInt(p1.getS2());
		int p1S3 = Integer.parseInt(p1.getS3());
		int p1S4 = Integer.parseInt(p1.getS4());
		
		int p2MayorI = Integer.parseInt(p2.getMayorI());
		int p2S1 = Integer.parseInt(p2.getS1());
		int p2S2 = Integer.parseInt(p2.getS2());
		int p2S3 = Integer.parseInt(p2.getS3());
		int p2S4 = Integer.parseInt(p2.getS4());
		
		int result = p1MayorI == p2MayorI ? 0 : (p1MayorI < p2MayorI ? -1 : 1);
		if(result!=0)
			return result;
		
		result = p1S1 == p2S1 ? 0 : (p1S1 < p2S1 ? -1 : 1);
		if(result!=0)
			return result;
		
		result = p1S2 == p2S2 ? 0 : (p1S2 < p2S2 ? -1 : 1);
		if(result!=0)
			return result;
		
		result = p1S3 == p2S3 ? 0 : (p1S3 < p2S3 ? -1 : 1);
		if(result!=0)
			return result;
		
		return result = p1S4 == p2S4 ? 0 : (p1S4 < p2S4 ? -1 : 1);
		
	}

//	@Override
//	public int compare(PolizaBean p1, PolizaBean p2) {
//		
//		int p1Mayor = Integer.parseInt(p1.getMayor());
//		int p1N2 = Integer.parseInt(p1.getN2());
//		int p1N3 = Integer.parseInt(p1.getN3());
//		int p1N4 = Integer.parseInt(p1.getN4());
//		int p1N5 = Integer.parseInt(p1.getN5());
//		int p1N6 = Integer.parseInt(p1.getN6());
//		
//		int p2Mayor = Integer.parseInt(p2.getMayor());
//		int p2N2 = Integer.parseInt(p2.getN2());
//		int p2N3 = Integer.parseInt(p2.getN3());
//		int p2N4 = Integer.parseInt(p2.getN4());
//		int p2N5 = Integer.parseInt(p2.getN5());
//		int p2N6 = Integer.parseInt(p2.getN6());
//		
//		int result = p1Mayor == p2Mayor ? 0 : (p1Mayor < p2Mayor ? -1 : 1);
//		if(result!=0)
//			return result;
//		
//		result = p1N2 == p2N2 ? 0 : (p1N2 < p2N2 ? -1 : 1);
//		if(result!=0)
//			return result;
//		
//		result = p1N3 == p2N3 ? 0 : (p1N3 < p2N3 ? -1 : 1);
//		if(result!=0)
//			return result;
//		
//		result = p1N4 == p2N4 ? 0 : (p1N4 < p2N4 ? -1 : 1);
//		if(result!=0)
//			return result;
//		
//		result = p1N5 == p2N5 ? 0 : (p1N5 < p2N5 ? -1 : 1);
//		if(result!=0)
//			return result;
//		
//		return result = p1N6 == p2N6 ? 0 : (p1N6 < p2N6 ? -1 : 1);
//		
//	}

}
