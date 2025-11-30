import java.util.Scanner;
public class Cajero{
	public static void main (String args[]){
		Scanner sc=new Scanner(System.in);
		int opcion;
		char continuar;
		double adeudo=1000, PagoAdeudo, MontoMes, MontoTotal=0;

		do{
		    System.out.println("Bienvenido al Cajero Luz Publica.");
		    System.out.println("A continuacion se muestran las opciones disponibles.");
		    System.out.println("1. Consulta");
		    System.out.println("2. Pago del mes");
		    System.out.println("3. Pago adeudo");
		    System.out.println("4. Salir");
		    opcion=sc.nextInt();

		    switch(opcion){
			case 1:
				System.out.println("Tu adeudo actual es de: $" + adeudo);
			break;
			case 2:
				System.out.print("Por favor, ingrese el monto del mes: $");
				MontoMes=sc.nextDouble();
				MontoTotal=adeudo+MontoMes;
				System.out.println("Este mes, usted debe un total de: $" + MontoTotal);
				System.out.println("El pago ha sido realizado con exito.");
			break;
			case 3:
				adeudo -=MontoTotal;
				if(adeudo<0) adeudo=0;
				System.out.println("El pago de su adeudo ha sido realizado. Por el momento su adeudo es de: $" + adeudo);
			break;
			case 4:
				System.out.println("Operacion finalizada. Gracias por su visita, vuelva pronto.");
			break;
			default:
				System.out.println("Opcion seleccionada invalida. Por favor intentelo de nuevo.");
		     }
		     if(opcion !=4)
				System.out.println("¿Desea realizar otra operacion?");
				continuar=sc.next().charAt(0);
		}while (continuar=='s' || continuar=='S');
	}
}
	