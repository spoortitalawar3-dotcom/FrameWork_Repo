package com.comcast.crm.generic.webdriverutility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class Java_Utility {
	public int getRandomnumber()
	{
		Random r=new Random();
		int randomnum = r.nextInt(5000);
		return randomnum;
	}
	public String getSysytemDateYYYYDDMM()
     {
		Date d=new Date();
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
		String date = sdf.format(d);
		return date;
		
		}
	public String getRequiredDateYYYYDDMM(int days)
	{
		Date d=new Date();
		SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd");
		String startdate = sim.format(d);
		Calendar cal = sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, days);
		String reqdate = sim.format(cal.getTime());
		return reqdate;
		
	}
	}
