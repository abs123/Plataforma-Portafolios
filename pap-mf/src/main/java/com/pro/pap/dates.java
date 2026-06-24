package com.pro.pap;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class dates {

	private final static Logger LOGGER = LoggerFactory.getLogger(dates.class);
	private static ArrayList <Date> dateList;
	
	static {
		dateList = new ArrayList<Date> ();
	
	}
	
	public dates(){
		dateList = new ArrayList<Date> ();
	}
	
	public void addDate(Date date){
		LOGGER.info("Cargada fecha: " + date);
		dateList.add(date);
		return ;
	}
	public static void loadDefault(){
		dateList.add(datefromString("20140101"));
		dateList.add(datefromString("20140203"));
		dateList.add(datefromString("20140317"));
		dateList.add(datefromString("20140417"));
		dateList.add(datefromString("20140418"));
		dateList.add(datefromString("20140501"));
		dateList.add(datefromString("20140916"));
		dateList.add(datefromString("20141102"));
		dateList.add(datefromString("20141117"));
		dateList.add(datefromString("20141212"));
		dateList.add(datefromString("20141225"));
	}
	
	public static Date datefromComp(int year, int month, int day){
		Calendar c = new GregorianCalendar();
		c.set(year,month-1,day);
		return c.getTime();
	}
	
	public static Date datefromString(String date){
		int year = Integer.parseInt(date.substring(0,4));
		int month= Integer.parseInt(date.substring(4,6));
		int day= Integer.parseInt(date.substring(6,8));
		return datefromComp(year,month,day);
	}
	
	public static boolean isHoliday(Date date){
		Calendar c = new GregorianCalendar();
		c.setTime(date);
		boolean inHabil = dateList.contains(date);
		boolean esSab = c.get(Calendar.DAY_OF_WEEK)==7;
		boolean esDom = c.get(Calendar.DAY_OF_WEEK)==1;
		boolean result = inHabil|esSab|esDom; 
		return result;
	}
	public static Date addDay(Date date, int days){
		Calendar c = new GregorianCalendar ();
		c.setTime(date);
		for (int i =0; i<days;i++){
			c.add(Calendar.DAY_OF_MONTH,1);
			if (isHoliday(c.getTime())){
				i--;
			}
		}
		return c.getTime();
	}
	
	public static Date addDay (Date date, int days, ArrayList <Integer> diasSemana, ArrayList<Integer> diasMes){
		Calendar c = new GregorianCalendar ();
		c.setTime(date);
		for (int i =0; i<days;i++){
			c.add(Calendar.DAY_OF_MONTH,1);
			if (isHoliday(c.getTime()) || !diasSemana.contains(new Integer(c.get(Calendar.DAY_OF_WEEK)))||!diasMes.contains(new Integer(c.get(Calendar.DAY_OF_MONTH))) ){
				i--;
			}
		}
		return c.getTime();
		
	}
	
	public static Date subDay (Date date, int days){
		Calendar c = new GregorianCalendar ();
		c.setTime(date);
		for (int i =0; i<days;i++){
			c.add(Calendar.DAY_OF_MONTH,-1);
			if (isHoliday(c.getTime())){
				i--;
			}
		}
		return c.getTime();
	}
	public static Date subDay (Date date, int days, ArrayList <Integer> diasSemana, ArrayList<Integer> diasMes){
		Calendar c = new GregorianCalendar ();
		c.setTime(date);
		for (int i =0; i<days;i++){
			c.add(Calendar.DAY_OF_MONTH,-1);
			if (isHoliday(c.getTime())|| !diasSemana.contains(new Integer(c.get(Calendar.DAY_OF_WEEK)))||!diasMes.contains(new Integer(c.get(Calendar.DAY_OF_MONTH)))){
				i--;
			}
		}
		return c.getTime();
	}
	public static void load (Connection conn, String calendarCode){
		try{
			String sql = "select * from catalogodiasInhabiles where codigocalendario = ?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, calendarCode);
			ResultSet rs = ps.executeQuery();
			dateList = new ArrayList<Date>();
			while (rs.next()){
				dateList.add(rs.getDate("fecha"));
			}
			rs.close();
			ps.close();
		}catch (Exception e){
			LOGGER.error("", e);
		}
	}
}
