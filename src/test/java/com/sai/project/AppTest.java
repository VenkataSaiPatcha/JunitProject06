package com.sai.project;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.Date;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AppTest 
{
	private static LogicalOperationService service;
	
	@BeforeAll
	public static void setUpOnce()
	{
		service = new LogicalOperationService(); 
	}
	
	@BeforeEach
	public void beforeTestMethod()
	{
		System.out.println("AppTest.beforeTestMethod()");
	}
	
	
	@Test
	public void testWithPositiveNumbers()
	{
		assertTrue(service.isPositive(10));
	}
	
	@Test
	public void testWithNegativeValues()
	{
		assertFalse(service.isPositive(-10));
	}
	@Test
	public void testWithNotNullValues()
	{
		assertNotNull(service.isNull(new Date()));
	}
	@Test
	public void testWithNullValues()
	{
		Date d = null;
		assertFalse(service.isNull(d));
	}
	
	@Test
	public void testShowSysDateOnWeekDays()
	{
		LocalDate ldt = LocalDate.now();
	LocalDate ldt1=	service.showSysDate(ldt);
	assertNotNull(ldt1);
	}
	@Test
	public void testShowSysDateOnWeekEndDays()
	{
		LocalDate ldt =LocalDate.now();
		ldt = ldt.plusDays(5);
		LocalDate ldt1= service.showSysDate(ldt);
		assertNull(ldt1);
	}
	
	
	
	@AfterEach
	public void afterTestMethod()
	{
		System.out.println("AppTest.afterTestMethod()");
	}
	@AfterAll
	public static void tearDown()
	{
		service=null;
	}
}
