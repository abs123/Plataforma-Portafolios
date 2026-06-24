package com.pro.pap.beans.pip;

import java.util.ArrayList;
import java.util.List;

public class SeriesOptions {
	
	public SeriesOptions(String name){
		this.name = name;
	}
	
	private String name;
	
	private List<double[]> data = new ArrayList<double[]>();

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<double[]> getData() {
		return data;
	}

	public void setData(List<double[]> data) {
		this.data = data;
	}
	
}
