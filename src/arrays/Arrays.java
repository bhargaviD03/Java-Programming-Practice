package arrays;

import java.util.Scanner;

public class Arrays {
	Scanner sc = new Scanner(System.in);
	public void displayArray() {
		int n = sc.nextInt();
//		int[] ar = new int[n];
		float[] ar = new float[n];
		for(int i=0;i<ar.length;i++) {
			ar[i]=sc.nextFloat();
		}
		for(int i=0;i<ar.length;i++) {
		  System.out.print(ar[i]+" ");  
		}
	}
	
	public void displayArrayReverseOrder() {
		int n = sc.nextInt();
		int[] ar = new int[n];
//		float[] ar = new float[n];
		for(int i=0;i<ar.length;i++) {
			ar[i]=sc.nextInt();
		}
		for(int i=ar.length-1;i>=0;i--) {
		  System.out.print(ar[i]+" ");  
		}
	}
	
	public void ArrayAtEvenindex() {
		int n = sc.nextInt();
		int[] ar = new int[n];
//		float[] ar = new float[n];
		for(int i=0;i<ar.length;i++) {
			ar[i]=sc.nextInt();
		}
		for(int i=0;i<ar.length;i++) {
			if(i%2==0) {
		  System.out.print(ar[i]+" "); 
			}
		}
	}
	
	public void ArrayAtOddindex() {
		int n = sc.nextInt();
		int[] ar = new int[n];
//		float[] ar = new float[n];
		for(int i=0;i<ar.length;i++) {
			ar[i]=sc.nextInt();
		}
		for(int i=0;i<ar.length;i++) {
			if(i%2==1) {
		  System.out.print(ar[i]+" "); 
			}
		}
	}
	
	
	public void EvenElementsArray() {
		int n = sc.nextInt();
		int[] ar = new int[n];
//		float[] ar = new float[n];
		for(int i=0;i<ar.length;i++) {
			ar[i]=sc.nextInt();
		}
		for(int i=0;i<ar.length;i++) {
			if(ar[i]%2==0) {
		  System.out.print(ar[i]+" "); 
			}
		}
	}
	
	public void average() {
		int n= sc.nextInt();
		float[] ar = new float[n];
		for(int i=0;i<ar.length;i++) {
			ar[i]=sc.nextInt();
		}
		float sum=0;
		float avg=0;
		for(int i=0;i<ar.length;i++) {
			sum = sum + ar[i];
			avg=sum/n;
			System.out.print(avg);
			
		}
	}
	public static void main(String[] args) {		
		Arrays a = new Arrays();
//		a.displayArray();
//		a.displayArrayReverseOrder();
//		a.ArrayAtEvenindex();
//		a.ArrayAtOddindex();
		a.EvenElementsArray();
//		a.average();
	}
}
