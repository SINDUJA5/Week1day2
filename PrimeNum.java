package week1day2;

public class PrimeNum {

	public static void main(String[] args) {

        int input = 13; 
        boolean isPrime = true; 

        if (input < 2) {
            isPrime = false; 
        } else {
            int i = 2; 
            while (i <= input / 2) {
                if (input % i == 0) {
                    isPrime = false; 
                    break;
                }
                i++;
            }
        }

        if (isPrime) {
            System.out.println(input + " is a Prime Number");
        } else {
            System.out.println(input + " is Not a Prime Number");
        }
	}
}