package com.orangehrm.exceptions;

public class InvaildBrowserException  extends RuntimeException{
	
	public InvaildBrowserException()
	{
		super("Invaild browser choosen.. choose chrome,firefox,edge");
	}

}
