package com.pro.base.utils;
//Permite administrar los hilos o manejar las copias de los hilos
public class ThreadLocalAudit {
	 private static final ThreadLocal<String> beforeState = new ThreadLocal<>();
	    private static final ThreadLocal<String> afterState = new ThreadLocal<>();

	    public static void setBeforeState(String state) {
	        beforeState.set(state);
	    }

	    public static String getBeforeState() {
	        return beforeState.get();
	    }

	    public static void setAfterState(String state) {
	        afterState.set(state);
	    }

	    public static String getAfterState() {
	        return afterState.get();
	    }

	    public static void clear() {
	        beforeState.remove();
	        afterState.remove();
	    }
}
