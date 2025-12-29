package junitTesting;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

//import junitTesting.StringRev;

class StringRevTest {

	@Test
	void test() {
		//StringRev rev = new StringRev();
		String str = "meyyarul";
		String expect = "lurayyem";
		String actual = StringRev.revString(str);
		assertEquals(expect, actual);
	}

}
