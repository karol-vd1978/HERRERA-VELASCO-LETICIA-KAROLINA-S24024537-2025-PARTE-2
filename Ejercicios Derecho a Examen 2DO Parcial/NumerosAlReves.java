import java.util.Scanner;
public class NumerosAlReves{
	public static void main (String args[]){
		Scanner sc=new Scanner(System.in);
		int[]Num=new int[10];
		
		for(int i=0; i<10; i++){	
			System.out.println("Ingrese el numero " + (i+1) + " :");
			Num[i]=sc.nextInt();
		}
		System.out.println("A continuacion se muestran los numeros en orden inverso.");
		for(int i=9; i>=0; i--){
			System.out.println(Num[i]);
		}
	}
}