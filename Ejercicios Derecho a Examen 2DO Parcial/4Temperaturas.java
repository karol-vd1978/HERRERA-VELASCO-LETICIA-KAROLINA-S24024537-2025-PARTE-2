import java.util.Scanner;
public class 4Temperaturas{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String[] paises = new String[4];
        double[][] temp = new double[4][3];
        double[] promedio = new double[4];
        for (int i = 0; i < 4; i++) {
            System.out.print("Nombre del país " + (i + 1) + ": ");
            paises[i] = sc.next();
            double suma = 0;
            for (int j = 0; j < 3; j++) {
                System.out.print("Temperatura mes " + (j + 1) + ": ");
                temp[i][j] = sc.nextDouble();
                suma += temp[i][j];
            }
            promedio[i] = suma / 3;
        }
        System.out.println("\nTemperaturas ingresadas:");
        for (int i = 0; i < 4; i++) {
            System.out.print(paises[i] + ": ");
            for (int j = 0; j < 3; j++) {
                System.out.print(temp[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("\nTemperatura media trimestral:");
        for (int i = 0; i < 4; i++) {
            System.out.println(paises[i] + ": " + promedio[i]);
        }
        int mayor = 0;
        for (int i = 1; i < 4; i++) {
            if (promedio[i] > promedio[mayor]) mayor = i;
        }

        System.out.println("\nPaís con mayor temperatura media: " + paises[mayor]);
    }
}
