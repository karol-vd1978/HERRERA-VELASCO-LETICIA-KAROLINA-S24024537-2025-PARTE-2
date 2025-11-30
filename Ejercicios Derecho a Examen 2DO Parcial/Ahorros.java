public class Ahorros{
	public static void main (String args[]){
	double ahorro=0, interes, Aacumulado=0, TotalAnual;
	System.out.println("¡Hola! A continuacion se mostrara cuanto haz ahorrado a largo de 1 año.");
		for(int meses=1; meses<=12; meses++){
			ahorro=(ahorro+500);
			interes=(ahorro*0.09);
			Aacumulado=(ahorro+interes);
			System.out.println("El mes " + meses + " obtuvo un ahorro acumulado de: $" + Aacumulado);
		}
	TotalAnual=Aacumulado;
	System.out.println("Despues de 12 meses usted obtuvo un ahorro total anual de: $" + TotalAnual);
	}
}		