import java.util.Scanner;
public class EscalaAlumnos{
	public static void main (String args[]){
		Scanner sc=new Scanner(System.in);
		int Aaprobados=0, Areprobados=0;
		double calif, sum=0, prom;

		for(int l=1; l<=5; l++){
			System.out.println("Ingrese la calificacion del alumno " + l + " °: ");
			calif=sc.nextDouble();
			sum=sum+calif;
		   if(calif>=6.0){
			Aaprobados++;
		   }else{
			Areprobados++;
		   }
		}
		prom=sum/5;
		System.out.println("Existe un total de: " + Aaprobados + " alumnos aprobados.");
		System.out.println("Por otro lado el total de alumnos reprobados es de: " + Areprobados);
		System.out.println("Obteniendo un promedio grupal de: " + prom);
	}
}