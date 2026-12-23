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
			for(int i=0;i<ar.length/2;i++) {
				System.out.print(ar[i]+" "); 
			}
			System.out.println();
		}
		
		
		public void middletoend() {
			int n=sc.nextInt();
			int[] ar = new int[n];
			for(int i=0;i<ar.length;i++) {
				ar[i]=sc.nextInt();
			}
			for(int i=ar.length/2;i<ar.length;i++) {
				System.out.print(ar[i]+" "); 
			}
			System.out.println();
		}
		 
		
		public void sumstarttomiddle() {
			int n=sc.nextInt();
			int[] ar = new int[n];
			int sum=0;
			for(int i=0;i<ar.length;i++) {
				ar[i]=sc.nextInt();
			}
			for(int i=0;i<ar.length/2;i++) {
				sum = sum + ar[i]; 
			}
			System.out.println(sum);
		}
		
		public void productstarttomiddle() {
			int n=sc.nextInt();
			int[] ar = new int[n];
			int product=1;
			for(int i=0;i<ar.length;i++) {
				ar[i]=sc.nextInt();
			}
			for(int i=0;i<ar.length/2;i++) {
				product = product * ar[i]; 
			}
			System.out.println(product);
		}
		
		public void summiddletoend() {
			int n=sc.nextInt();
			int[] ar = new int[n];
			int sum=0;
			for(int i=0;i<ar.length;i++) {
				ar[i]=sc.nextInt();
			}
			for(int i=ar.length/2;i<ar.length;i++) {
				sum = sum + ar[i]; 
			}
			System.out.print(sum);
		}
		
		public void productmiddletoend() {
			int n=sc.nextInt();
			int[] ar = new int[n];
			int product=1;
			for(int i=0;i<ar.length;i++) {
				ar[i]=sc.nextInt();
			}
			for(int i=ar.length/2;i<ar.length;i++) {
				product = product * ar[i]; 
			}
			System.out.print(product);
		}
	public static void main(String[] args) {
		ArrayTraversal array = new ArrayTraversal();
		array.ArrayProduct();
		array.starttomiddle();
		array.middletoend();
		array.sumstarttomiddle();
		array.productstarttomiddle();
		array.summiddletoend();
		array.productmiddletoend();
	}

}
