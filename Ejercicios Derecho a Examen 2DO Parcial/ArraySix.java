import java.util.Scanner;
public class ArraySix{
	public static void main (String args[]){
		Scanner sc=new Scanner(System.in);
		double[] Calif=new double[6];
		double sum=0, prom, C;
		
		for(int n=0; n<6; n++){
			System.out.print("Calificacion del estudiante " + (n+1) + " : ");
			Calif[n]=sc.nextDouble();
			sum=(sum+Calif[n]);
		}
		System.out.println("Se muestra a continuacion la lista de las calificaciones.");
		for(int n=0; n<Calif.length; n++){
			C=Calif[n];
			System.out.println(C + " ");
		}
		prom=(sum/6);
		System.out.println("El promedio final es de: " + prom);
	}
}
			
