package arrays;

import java.util.Scanner;


public class ArrayTraversal {
	Scanner sc = new Scanner(System.in);
	
		public void ArrayProduct() {
			int n=sc.nextInt();
			int product=1;
			int[] ar = new int[n];
			for(int i=0;i<ar.length;i++) {
				ar[i]=sc.nextInt();
			}
			for(int i=0;i<ar.length;i++) {
				 product =product * ar[i]; 
	 
			}	
			System.out.println(product);
		}
		
		
		public void starttomiddle() {
			int n=sc.nextInt();
			int[] ar = new int[n];
			for(int i=0;i<ar.length;i++) {
				ar[i]=sc.nextInt();
			}
			for(int i=ar.length/2;i<ar.length;i++) {
				System.out.println(ar[i]); 
	 
			}	
		}
	public static void main(String[] args) {
		ArrayTraversal array = new ArrayTraversal();
//		array.ArrayProduct();
		array.starttomiddle();
	}

}
