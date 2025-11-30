import java.util.Scanner;
public class Retiros{
	public static void main (String args[]){
		Scanner sc=new Scanner(System.in);
		char continuar;
		double saldo=5000, retiro;

		do{
		    System.out.println("Bienvenid@, usted cuenta con un saldo disponible de: $" + saldo);
		    System.out.print("Por favor, ingrese el monto que desea retirar: $");
		    retiro=sc.nextDouble();

		    if(retiro>saldo){
			System.out.println("Fondos insuficientes. Por favor intente de nuevo.");
		    }else{
			saldo=saldo-retiro;
			System.out.println("Su retiro ha sido realizado. Usted tiene un nuevo saldo de: $" + saldo);
		    }
		    System.out.println("¿Desea realizar otro retiro? (si/no)");
		    continuar=sc.next().charAt(0);
		}while (continuar=='s' || continuar=='S');
		System.out.println("Gracias por su preferencia. Vuelva pronto.");
	}
}