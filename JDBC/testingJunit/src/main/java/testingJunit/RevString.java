package testingJunit;

public class RevString {
	String revString(String s) {
		int length = s.length();
		String s1 ="";
		for(int i = 0;i<length;i++) {
			s1 = s.charAt(i) + s1 ;
		}
		return s1;
		
	}
	
}
