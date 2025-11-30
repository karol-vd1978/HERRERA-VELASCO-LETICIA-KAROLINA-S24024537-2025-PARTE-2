import java.util.Scanner;
public class Ventas{
	public static void main (String args[]){
		Scanner sc=new Scanner(System.in);
		double[] Venta=new double[7];
		double VentaM=0, Totales=0;
		int DiaMayor=0;
		
		for(int m=0; m<7; m++){
			System.out.print("Ingrese el monto de la venta del dia " + (m+1) + " :$");
			Venta[m]=sc.nextDouble();
			Totales=(Totales+Venta[m]);

			if(Venta[m]>VentaM){
			   VentaM=Venta[m];
			   DiaMayor=m+1;
			}
		}
		System.out.println("En la semana se obtuvo una venta total de: $" + Totales);
		System.out.println("Siendo asi el " + DiaMayor + " el dia con mas ventas.");
	}
}