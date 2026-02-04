import java.util.Scanner;

public class Lcm {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Numbers : ");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int i=1;
		for(i=1;;i++) {
			for(int j=1;j<=a*b;j++) {
				if((a*i) == (b*j)) {
					System.out.println("Lcm is : " + (a*i));
				return;	
				}
			}
		
		}
		

	}

}
