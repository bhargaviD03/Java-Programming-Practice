package interviewQuestions;

import java.util.Scanner;

public class Test {
	
	Scanner sc= new Scanner(System.in);
	public void Palindrome() {
		
		int n = sc.nextInt();
		int original =n;
		int temp;
		int rev=0;
		while (n>0) {
			temp = n%10;
			rev = rev*10 +temp;
			n=n/10;
		}
			System.out.println(rev);
			if(original==rev) {
				System.out.println("Palindrome");
			}else {
				System.out.println("Not a Palindrome");
			}
			
	}
	
	
	public void prime() {
		int n = sc.nextInt();
		boolean isPrime= true;
		
		if(n<=1) {
			isPrime= false;
		}else {
			for(int i =2 ;i*i<=n;i++) {
				if(n%i==0) {
					isPrime=false;
					break;
				}
			}
		}
		
		if(isPrime) {
			System.out.println("Prime");
		}else {
			System.out.println("Not a Prime");
		}
	}
	
	
	
	public void factorial() {
		int n =sc.nextInt();
		int fact =1;
		for(int i=1;i<=n;i++) {
			fact = fact *i;
		}
		System.out.println(fact);
		
	}
	
	
	public void Fibonacci() {
		int n= sc.nextInt();
		int a=0;
		int b=1;
		
		for(int i=0;i<n;i++) {
			System.out.println(a+" ");
			
			int c = a+b;
			
			a=b;
			b=c;
		}
				
	}
	
	public void armstrong() {
		int n = sc.nextInt();
		int initial = n;
		int cube=0;
		int temp;
		while(n>0) {
			temp = n%10;
			cube = cube +(int) Math.pow(temp, 3);
			n=n/10;
		}
		System.out.println(cube);
		
		if(initial==cube) {
			System.out.println("Armstrong number");
			
		}else {
			System.out.println("Not an Armstrong number");
		}
		
	}
	
	public void sumofdigits() {
		int n= sc.nextInt();
		int digit=0;
		int sum=0;
		while(n>0) {
			
			digit = n%10;
			sum = sum + digit;
			n=n/10;
			
		}
		System.out.println(sum);
	}
	
	public void countdigits() {
		int n= sc.nextInt();
		int count=0;
		while(n>0) {
			count++;
			n=n/10;
			
		}
		System.out.println(count);
	}
	
	public void reverseusingstring() {
		String str = sc.nextLine();
		
		for(int i = str.length()-1;i>=0;i--) {
			System.out.println(str.charAt(i));
		}
	}
	
	
	
	
	public static void main(String[] args) {
		Test t = new Test();
//		t.Palindrome();
//		t.prime();
//		t.factorial();
//		t.Fibonacci();
//		t.armstrong();
//		t.sumofdigits();
//		t.countdigits();
		t.reverseusingstring();
	}

}
