import java.util.Scanner;
public class Multiplicaciones{
	public static void main (String args[]){
		Scanner sc=new Scanner(System.in);
		int Num, Resultado;
		System.out.println("Por favor, escribe el numero del que deseas saber su tabla de multiplicar: ");
		Num=sc.nextInt();
			for(int i=1; i<=10; i++){
				Resultado=(Num*i);
				System.out.println(Num + "*" + i + "=" + Resultado);
			}
	}
}
			