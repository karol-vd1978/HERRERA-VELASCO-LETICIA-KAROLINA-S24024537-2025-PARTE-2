import java.util.Scanner;
public class Idiomas{
	public static void main (String args[]){
		Scanner sc=new Scanner(System.in);
		int[][] Alumno=new int[3][4];
		int Niveles, idioma;

		for(int i=1; i<12; i++){
			System.out.println("Estudiante No. " + i + " :");
			System.out.println("Lista de Niveles Disponibles: ");
			System.out.println("0. Basico");
			System.out.println("1. Medio");
			System.out.println("2. De Perfeccionamiento");
			System.out.println("Ingrese el nivel del estudiante: ");
			Niveles=sc.nextInt();
			
			System.out.println("Lista de Idiomas que se imparten: ");
			System.out.println("0. Ingles");
			System.out.println("1. Frances");
			System.out.println("2. Aleman");
			System.out.println("3. Ruso");
			System.out.println("Ingrese el idioma que esta practicando el estudiante:");
			idioma=sc.nextInt();
			
			Alumno[Niveles][idioma]++;
		}
		System.out.println("A continuacion se muestra la tabla de los estudiantes.");
		for(int i=0; i<3; i++){
			for(int j=0; j<4; j++){
				System.out.println(Alumno[i][j]+ "\t");
			}
		System.out.println();
		}
	}
}
		
