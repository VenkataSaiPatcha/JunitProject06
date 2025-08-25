package com.sai.project;

import java.time.LocalDate;
import java.util.Date;

public class LogicalOperationService 
{
    public boolean isPositive(int x) //method-1
    {
    	if(x<=0)
    		return false;
    	else
    		return true;
    }
    public boolean isNull(Date d)
    {
    	if(d==null)
    		return false;
    	else 
    		return true;
    }
    
    public LocalDate showSysDate(LocalDate date)
    {
    	int weekNo =date.getDayOfWeek().getValue();
    	System.out.println("Week no :"+weekNo);
    	if(weekNo==6 || weekNo==7)
    		return null;
    	else
    		return date;
    }
}
