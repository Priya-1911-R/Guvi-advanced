package test;
import java.util.Scanner;
public class Main2 {
		public static void main(String[] args) {
			// TODO Auto-generated method stub
			Scanner obj=new Scanner(System.in);
		  // size of array

	        int[] arr = null;  // declare array
	        // Input values into array
	        for (int i = 0; i < arr.length; i++) {
	            arr[i] = obj.nextInt();
	        }
	        for (int i = 0; i < arr.length; i++) {
	        	 if(arr[i]%2==0) {
	        		 System.out.println(arr[i]+" ");
	        	 }else {
	        		 System.out.println(arr[i]+" ");
	        	 }
	        }
	       
			
		} 
		

}
