package TestArithmatic;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import examTest.Testing;

public class CaclculatorTesting {
	private Testing ar = new Testing();
	
	@Test
	public void testSub() {
		int expected = 20;
		int actual = ar.sum(15,5);
		
		assertEquals(expected, actual);
	}
	
	@Test
	public void testMul() {
		int expected = 20;
		int actual = ar.mul(10, 2);
		assertEquals(expected,actual);
	}
}
