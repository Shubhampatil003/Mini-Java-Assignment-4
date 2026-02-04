import java.util.Scanner;

public class EvenInRange {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter Range :");
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		System.out.println("Even Numbers in Given range are : ");
		
		for(int i=a;i<=b;i++) {
			if(i%2==0)
				System.out.println(i);
		}
		
	}

}
