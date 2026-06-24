package com.pro.pap.beans.conta;

public class SummaryDetail {
	private String desc;
	private Integer qty;
	private Double amount;
	private String code;
	private String msg;
	
	public SummaryDetail(){};
	
	public SummaryDetail(String desc, Integer qty, Double amount){
		this.desc = desc;
		this.qty = qty;
		this.amount = amount;
	};
	
	public SummaryDetail(String desc){
		this.desc = desc;
		this.qty = 0;
		this.amount = 0d;
	};
	
	public String getDesc() {
		return desc;
	}
	public void setDesc(String desc) {
		this.desc = desc;
	}
	public Integer getQty() {
		return qty;
	}
	public void setQty(Integer qty) {
		this.qty = qty;
	}
	public Double getAmount() {
		return amount;
	}
	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public void add2Amount(double amount){
		this.amount = this.amount.doubleValue() + amount;
		this.qty++;
	}
	public void addAmount(double amount){
		this.amount = this.amount.doubleValue() + amount;
	}
	public void addQty(int qty){
		this.qty = this.qty.intValue() + qty;
	}
}
