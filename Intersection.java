package week1day2;

public class Intersection {

	public static void main(String[] args) {
		   int[] arr1 = {5, 6, 8, 11, 2};
	        int[] arr2 = {6, 7, 3, 9, 4};

	        System.out.print("Intersection: ");
	        for (int i = 0; i < arr1.length; i++) {
	            for (int j = 0; j < arr2.length; j++) {
	                if (arr1[i] == arr2[j]) 
	                { 
	                    System.out.print(arr1[i] + " ");
	                }
	            }
	        }
	}
}