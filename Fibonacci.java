package week1day2;

public class Fibonacci {

	public static void main(String[] args) {
		int s=7,n1=0,n2=1,n3;
		System.out.println(n1+","+n2);
		for(int i=2;i<=s;i++) {
		n3=n1+n2;
		System.out.println(n3);
		n1=n2;
		n2=n3;
		}
		
	}

}
																																																																				