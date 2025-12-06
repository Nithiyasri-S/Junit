package com;



import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

public class Assert {
	
	
	@BeforeEach
	public void before() {
		System.out.println("before");
	}
	@Test
	public void testEquals() {
	    assertEquals(10, 5 + 5);
	}
	@Test
	public void testNotEquals() {
	    assertNotEquals(20, 5 + 10);
	}
	@Test
	public void testTrue() {
	    assertTrue((10 < 110)&& (10>5));
	}
	@Test
	public void testFalse() {
	    assertFalse(10 < 5);
	}
	@Test
	public void testNull() {
	    String str = null;
	    assertNull(str);
	}
	@Test
	public void testNotNull() {
	    String str = "Hello";
	    assertNotNull(str);
	}
	@Test
	public void testSame() {
	    String str1 = "Java";
	    String str2 = str1;
	    assertSame(str1, str2);
	}
	@Test
	public void testNotSame() {
	    String str1 = new String("Java");
	    String str2 = new String("Java");
	    assertNotSame(str1, str2);
	}
	
	@Test
	public void testArray() {
		int [] a= {10,40,50};
		int [] b= {10,40,50};
		assertArrayEquals(a,b);

	}
	@AfterEach
	public void after() {
		System.out.println("after");
	}

}
