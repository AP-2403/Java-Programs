import java.util.*;
public class B1{
	public static void main(String[] args){
		Scannner sc=new Scanner(System.in);
		System.out.println("Enter 3 number: ");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		int lar;
		if(a>b){
			lar=(a>c)?a:c;
		}
		else if(b>c){
			lar=(b>a)?b:a;
		}
		else if(c>a){
			lar=(c>b)?c:b;
		}
		System.out.println("Largest: "+ lar);
		sc.close();
		
	}
}	