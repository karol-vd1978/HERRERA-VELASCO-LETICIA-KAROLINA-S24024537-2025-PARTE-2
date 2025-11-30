import java.util.Scanner;
public class ArrayEigth{
	public static void main (String args[]){
		Scanner sc=new Scanner(System.in);
		int[] Numero=new int[8];
		int BuscarNum;
		boolean encontrar;
		
		for(int k=0; k<8; k++){
			System.out.println("Numero " + (k+1) + " :");
			Numero[k]=sc.nextInt();
		}
		System.out.println("¿Que numero desea buscar?");
		BuscarNum=sc.nextInt();
		encontrar=false;

		for(int Num2:Numero) {
			if(Num2==BuscarNum){
				encontrar=true;
				break;
			}
		}
		if(encontrar){
			System.out.println("El numero que seleccionaste se encuentra dentro del arreglo.");
		}else{
			System.out.println("El numero que selecciono no se encuentra dentro del arreglo.");
		}
	}
}
		
		
		