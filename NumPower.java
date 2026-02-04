import java.util.Scanner;

public class NumPower {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number : ");
		int n=sc.nextInt();
		System.out.println("Enter Power : ");
		int a=sc.nextInt();
		
		double pow=Math.pow(n, a);
		System.out.println("Power of number is : " + pow);
		
	}

}
