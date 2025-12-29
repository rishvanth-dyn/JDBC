package testingJunit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class RevStringTest {

	@Test
	void test() {
		RevString rev = new RevString();
		String str = "meyyarul";
		String expect = "lurayyem";
		String actual = rev.revString(str);
		assertEquals(expect, actual);
	}

}
