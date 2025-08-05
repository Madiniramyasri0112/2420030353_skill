package myproject;

public class array_2D {
	 public static void main(String[] args) {
	        int[] array1 = {1, 2, 3, 4, 5};
	        int[] array2 = {5, 4, 3, 2, 1};

	        if (array1.length != array2.length) {
	            System.out.println("Arrays must be of the same length.");
	            return;
	        }

	        int[] sumArray = new int[array1.length];

	        for (int i = 0; i < array1.length; i++) {
	            sumArray[i] = array1[i] + array2[i];
	        }

	        System.out.print("Sum of arrays: ");
	        for (int num : sumArray) {
	            System.out.print(num + " ");
	        }
	    }
}
