import java.util.Scanner;
public class Nombres10{
	public static void main (String args[]){
		Scanner sc=new Scanner(System.in);
		String nom;
		int i=1;
		while(i<=10){
			System.out.println("Por favor ingresa el nombre no. " + i + " :");
			nom=sc.nextLine();
			i++;
		}
	}
}