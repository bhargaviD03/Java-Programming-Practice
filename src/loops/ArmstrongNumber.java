package loops;

import java.util.Scanner;

public class ArmstrongNumber {
	
		public void checkArmstrong(int n){
			int arm=0;
			int last =0;
			int temp=n;
			int count=countDigits(n);
			while(n>0) {
				last = n%10;	
				arm = arm+(int)Math.pow(last, count);
				n=n/10;	
			}
			if(temp==arm) {
				System.out.println("Armstrong");
			}else {
				System.out.println("Not a Armstrong");
			}
		}
			
			public int countDigits(int n) {
				int count =0;
				int resu=0;
				while(n>0) {
				resu=n%10;
				count++;
				n=n/10;
				}
				return count;
			}

	public static void main(String[] args) {
		ArmstrongNumber res = new ArmstrongNumber();
		Scanner sc = new Scanner(System.in);
		int n= sc.nextInt();
		sc.close();
		System.out.println(res.countDigits(n));
		res.checkArmstrong(n);
	}

}
