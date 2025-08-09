package week1day2;

public class Palindrome {

	public static void main(String[] args) {
		int num = 34343; 
        int temp = num;  
        int reversedNum = 0;
        for (int i = num; i > 0; i = i / 10) {
            int digit = i % 10;        
            reversedNum = (reversedNum * 10) + digit; 
        }
        if (temp == reversedNum) {
            System.out.println(temp + " is a palindrome number");
        } else {
            System.out.println(temp + " is not a palindrome number");

	}

	}
}

