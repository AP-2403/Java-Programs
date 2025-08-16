import java.util.*;
class Multiply extends Thread {
	
	public void run(){
		System.out.println(Thread.currentThread().getName()+" With Priority "+Thread.currentThread().getPriority());
	}		
}	
public class Exp1c{
	public static void main(String []args){
       		Multiply m1=new Multiply();
		Multiply m2=new Multiply();
		Multiply m3=new Multiply();
		Multiply m4=new Multiply();
		Multiply m5=new Multiply();
		m1.setName("M1");	
		m2.setName("M2");
		m3.setName("M3");

		m4.setName("M4");
		m5.setName("M5");

		m1.setPriority(Thread.MIN_PRIORITY);
		m2.setPriority(Thread.MAX_PRIORITY);
		m1.start();
		m2.start();
		m3.start();
		m4.start();
		m5.start();
	}
}