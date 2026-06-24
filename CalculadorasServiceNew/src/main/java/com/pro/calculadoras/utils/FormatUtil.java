package com.pro.calculadoras.utils;

import java.sql.Time;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FormatUtil {
	
	public static String formatString(String text, int length, String fillChar){
		return formatString(text, length, fillChar, false);
	}
	
	public static String formatString(String text, int length, String fillChar, boolean fillLeft){
		if(text == null){
			text = "";
		}
		int currSize = text.length();
		String missing = "";
		for(int x = 0; x < length - currSize; x++){
			missing += fillChar;
		}
		return fillLeft ? missing + text : text + missing;
	}
	
	public static String formatNumber(Object number, int intNum, int decNum){
		Double num = null;
		
		if (number == null) {
			num = 0d;
		}else if(number instanceof Integer){
			num = ((Integer) number).doubleValue();
		}else if(number instanceof Long){
			num = ((Long) number).doubleValue();
		}else if(number instanceof Float){
			num = ((Float) number).doubleValue();
		}else if(number instanceof String){
			num = Double.parseDouble((String)number);
		}else if(number instanceof Double){
			num = (Double) number;
		}
		
		intNum = num < 0 ? intNum - 1 : intNum;  
		
		String intf = "";
		String decf = "";
		for(int i=0; i<intNum; i++){
			intf += "0";
		}
		for(int d=0; d<decNum; d++){
			decf += "0";
		}
		DecimalFormat df = new DecimalFormat( intf + "." + decf);
		return df.format(num.doubleValue()).replace(".", "");
	}
	
	public static String formatNumber(Object number, int intNum, int decNum, boolean decimalDot){
		Double num = null;
		String result = null;
		
		if (number == null) {
			num = 0d;
		}else if(number instanceof Integer){
			num = ((Integer) number).doubleValue();
		}else if(number instanceof Long){
			num = ((Long) number).doubleValue();
		}else if(number instanceof Float){
			num = ((Float) number).doubleValue();
		}else if(number instanceof String){
			num = Double.parseDouble((String)number);
		}else if(number instanceof Double){
			num = (Double) number;
		}
		
		intNum = num < 0 ? intNum - 1 : intNum;  
		
		String intf = "";
		String decf = "";
		for(int i=0; i<intNum; i++){
			intf += "0";
		}
		for(int d=0; d<decNum; d++){
			decf += "0";
		}
		DecimalFormat df = new DecimalFormat( intf + "." + decf);
		
		
		result = df.format(num.doubleValue());
		if(!decimalDot){
			result = result.replace(".", "");
		}
		
		return result;
	}
	
	public static String formatDate(Object datetime, String fmt){
		Date rdate = null;
		
		if(datetime instanceof Time){
			rdate = new Date(  ((Time)datetime).getTime() );
		}else if(datetime instanceof Date){
			rdate = (Date) datetime;
		}
		else if(datetime instanceof String){
			return (String) datetime;
		}
		
		if(rdate == null){
			return formatString(null,fmt.length(), " ");
		}else{
			SimpleDateFormat sdf = new SimpleDateFormat(fmt);
			return sdf.format(rdate);
		}
	}
	
	public static String preProcessDateProperty(String data, Date date){
		String prop = data;
		Pattern pattern = Pattern.compile("@@(\\S+?)@@");
		Matcher matcher = pattern.matcher(prop);
		while(matcher.find()){
			String format = matcher.group(1);
			String replacer;
			if(format.equalsIgnoreCase("sysmilis")){
				replacer = System.currentTimeMillis() + "";
			}else{
				SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
			//	SimpleDateFormat sdf = new SimpleDateFormat(format, new Locale("es","MX"));

				replacer = sdf.format(date).toUpperCase();
			}
			prop = prop.replaceAll("@@" + format + "@@", replacer);
		}
		return prop;
	}
	
	public static String preProcessDatePropertySecurity(String data, Date date){
		String prop = data;
		Pattern pattern = Pattern.compile("@@(\\S+?)@@");
		Matcher matcher = pattern.matcher(prop);
		while(matcher.find()){
			String format = matcher.group(1);
			String replacer;
			if(format.equalsIgnoreCase("sysmilis")){
				replacer = System.currentTimeMillis() + "";
			}else{
				SimpleDateFormat sdf = new SimpleDateFormat(format, new Locale("es","MX"));
				replacer = sdf.format(date).toUpperCase();
			}
			prop = prop.replaceAll("@@" + format + "@@", replacer);
		}
		return prop;
	}
	
	
	
	public static String preProcessDateProperty(String data, String fondo, Date date){
		String prop = data;
		if(fondo != null)
			prop = data.replace("@@fondo@@", fondo);
//		prop = prop.replaceAll("@@" + fondo + "@@", fondo);
		Pattern pattern = Pattern.compile("@@(\\S+?)@@");
		Matcher matcher = pattern.matcher(prop);
		while(matcher.find()){
			String format = matcher.group(1);
			String replacer;
			if(format.equalsIgnoreCase("sysmilis")){
				replacer = System.currentTimeMillis() + "";
			}else{
				SimpleDateFormat sdf = new SimpleDateFormat(format, new Locale("es","MX"));
				replacer = sdf.format(date).toUpperCase();
			}
			prop = prop.replaceAll("@@" + format + "@@", replacer);		
		}
		return prop;
	}
	
	public static String preProcessWellFormmedDir(String data){
		String prop = data;
		if(!prop.endsWith("/")){
			prop = prop + "/";
		}
		return prop;
	}
}
