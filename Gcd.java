import java.util.Scanner;

public class Gcd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Numbers : ");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int arr[]=new int[a];
		int brr[]=new int[b];
		int j=0,k=0;
		
		for(int i=1;i<=a;i++) {
			if(a%i==0) {
				arr[j]=i;
				j++;
			}
		}
		for(int i=1;i<=b;i++) {
			if(b%i==0) {
				brr[k]=i;
				k++;
			}
		}
		int gcd=1;
		for(int i=0;i<j;i++) {
			for(int m=0;m<k;m++) {
				if (arr[i]==brr[m]) {
					if(arr[i]>gcd) {
						gcd=arr[i];
					}
					
					
				}
			}
		}
		System.out.println("GCD of given numbers is : " + gcd);

	}

}
