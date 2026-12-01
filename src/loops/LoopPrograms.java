
package loops;

import java.util.Scanner;

public class LoopPrograms {
	Scanner sc = new Scanner(System.in);
	public void sumOfDigits(){
		System.out.println("Enter the input:");
		int n = sc.nextInt();
		int sum=0;
		int temp=0;
		while(n>0) {
			temp=n%10;
			sum= sum+temp;
			n=n/10;	
		}
		System.out.print(sum + " ");
	}
	
	public void countDigit() {
		System.out.println("Enter the input:");
		int n = sc.nextInt();
		int count=0;
		while(n>0) {
			int digit= n % 10;
			count ++;
			n=n/10;
		}
		System.out.print(count); 
		
	}
	
	public void Factors() {
		System.out.println("Enter the input:");
		int n = sc.nextInt();
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				System.out.print(i+" ");
			}
			
		}
	}
	
	public void countFactors() {
		System.out.println("Enter the input:");
		int n = sc.nextInt();
		int count=0;
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				count++;
			}
		}
		System.out.print(count);
	}
	
	public boolean prime(int n) {
//		System.out.println("Enter the input:");
//		n = sc.nextInt();
		if (n <= 1) {
	        return false;
		}else {
		for(int i=2;i*i<=n;i++) {
			if(n%i==0) {
				return false;
			}
			}
		return true;
		}
		
	}
	
	public void primeCountTilln() {
		System.out.println("Enter the input:");
		int n = sc.nextInt();
		int count=0;
		for(int i=1;i<=n;i++) {
				if(prime(i)) {
					System.out.print(i+" ");
					count++;
				}
			}
			
		}

	public void primeBetween(int n1,int n2) {
		for(int i=n1;i<=n2;i++) {
			if(prime(i)) {
			System.out.println(i);
			}
		}
	}
	
	
	public void firstNprimecount(int n) {
		int count=0;
		for(int i=2;count<n;i++) {
			if(prime(i)) {
			System.out.println(i);
			count++;
			}
		}
		System.out.println("Total count :"+count);
	}
	
	public void firstNprime(int n) {
		int count=0;
		for(int i=2;count<n;i++) {
			if(prime(i)) {
			System.out.println(i);
			count++;
			}
		}

	}
	
	public void primebetween(int n1, int n2) {
	    for (int i = n1; i <= n2; i++) {
	        if (i <= 1) {
	            continue;
	        }
	        boolean isPrime = true;
	        for (int j = 2; j * j <= i; j++) {

	            if (i % j == 0) {
	                isPrime = false;
	                break;
	            }
	        }
	        if (isPrime) {
	            System.out.println(i);
	        }
	    }
	}
	
	public void GCD(int n1,int n2) {
		int min = n1<n2?n1:n2;
		for(int i=min; i>=1;i--) {
			if(n1%i==0 && n2%i==0) {
			System.out.println(i);
			break;
			}
		}
	}
	
	public void CommonFactorsofNandM(int n,int m) {
		int min = n<m?n:m;
		for(int i=min;i>=1;i--) {
			if(n%i==0 && m%i==0) {
				System.out.print(i+" ");
			}
		}
	}
	
	public void CommonFactorsofNandMuptoinputa(int n,int m) {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int count =0;
		int max = n<m?n:m;
		for(int i=max;count<a;i++) {
			if(i%n==0 && i%m==0) {
				System.out.print(i+" ");
				count ++;
			}	
		}
	}
	
	
	public void EuclideanAlgorithm(int n,int m) {
		int min = n<m?n:m;
		int hcf=0;
		for(int i=min;i>=1;i--) {
			if(n%i==0 && m%i==0) {
				hcf = i;
				break;
			}
		}
		 int lcm = (n * m) / hcf;
		    System.out.println("HCF: " + hcf);
		    System.out.println("LCM: " + lcm);
	}
	
	
	public void LCM(int n ,int m) {
		int hcf =0;
		int min= n<m?n:m;
		for(int i=min;i>=1;i--) {
			if(n%i==0 && m%i==0) {
				hcf=i;
				break;
			}
		}
		int lcm = n*m/hcf;
		System.out.println(lcm);
	}
	
	public void LCF(int n,int m) {
		int min = n<m?n:m;
		for(int i=1;i<=min;i++) {
			if(n%i==0 && m%i==0) {
				System.out.print(i+" ");
				
			}
		}
	}
	
	
	public void LCFexlcuding1and2(int n,int m) {
		int count=0;
		int min = n<m?n:m;
		for(int i=1;i<=min;i++) {
			if(n%i==0 && m%i==0) {
				count++;
				if(count==3) {
				System.out.print(i+" ");
				}
			}
		}
	}
	
	public void naturalNumDesc(int n) {
		for(int i=n;i>=1;i--) {
			System.out.println(i);
		}
	}
	
	public void EvenNumDesc(int n) {
		for(int i=n;i>=1;i--) {
			if(i%2==0) {
			System.out.println(i);
			}
		}
	}
	public void Mulof3and5NumDesc(int m) {
		for(int i=m;i>=1;i--) {
			if(i%3==0 && i%5==0) {
			System.out.println(i);
			}
		}
	}
	
	public void Mulof3and5tillN(int N) {
		int count =0;
		for(int i=1;count<N;i++) {
			if(i%3==0 && i%5==0) {
			System.out.println(i);
			count++;
			break;
			}
		}
	}
	
	public void SumEvenDigits() {
		int n = sc.nextInt();
		int sum = 0;
		int temp =0;
		while(n>0) {
			temp= n%10;
			 if (temp % 2 == 0) {
		            sum = sum + temp;
			}
			n=n/10;
		}
		System.out.println(sum);
		
	}
	
	public void palindrome() {
		int n = sc.nextInt();
		int original=n;
		int rev = 0;
		int digit =0;
		while(n>0) {
			digit= n%10;
		    rev=digit+rev *10;
			n=n/10;
		}
		System.out.println(rev);
		if(original==rev) {
			System.out.println("Palindrome");
		}else {
			System.out.println("Not a Palindrome");
		}
	}
	public static void main(String[] args) {
		LoopPrograms L = new LoopPrograms();
//		L.sumOfDigits();
//		L.countDigit();
//		L.Factors();
//		L.countFactors();
//		L.prime();
//		L.primecount();
//		L.primeBetween(2, 40);
//		L.firstNprimecount(5);
//		L.firstNprime(5);
//		L.primebetween(10, 20);
//		L.GCD(12, 18);
//		L.CommonFactorsofNandM(8,12);
//		L.CommonFactorsofNandMuptoinputa(3,4);
//		L.EuclideanAlgorithm(12,18);
//		L.LCM(10,20);
//		L.LCF(15,30);
//		L.LCFexlcuding1and2(10,20);
//		L.naturalNumDesc(10);
//		L.EvenNumDesc(10);
//		L.Mulof3and5NumDesc(100);
//		L.Mulof3and5tillN(20);
//		L.SumEvenDigits();
		L.palindrome();
	}

}
