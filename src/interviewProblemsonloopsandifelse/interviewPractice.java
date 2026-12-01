package interviewProblemsonloopsandifelse;

import java.util.Scanner;

public class interviewPractice {
	Scanner sc = new Scanner(System.in);
	public void EvenOrOdd() {
		System.out.println("Enter the number:");
		int n = sc.nextInt();
		for(int i=0;i<=n;i++) {
			if(n%2==0) {
				System.out.println("Even");	
			}else
				System.out.println("Odd");
				break;
			}
		}
	
	public void Multable() {
		System.out.println("Enter the number of table u need :");
		int count=0;
		int n = sc.nextInt();
		for(int i=1;count<20;i++) {
			int Mul=n*i;
			System.out.println(n+"x"+i+"="+Mul);
			count++;
		}
		}
	
	public void Factorial() {
		int n = sc.nextInt();
		int fact=1;
		 if(n < 0) {
		        System.out.println("Factorial is not defined for negative numbers");
		    }else {
		for(int i=1;i<=n;i++) {
			fact = fact*i;
		}
		    }
		System.out.println(fact);
	}
	
	public static void main(String[] args) {
		interviewPractice I = new interviewPractice();
//			I.EvenOrOdd();
//			I.Multable();
			I.Factorial();
	}

}
