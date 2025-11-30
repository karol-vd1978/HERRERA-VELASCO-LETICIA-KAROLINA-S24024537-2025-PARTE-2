import java.util.Scanner;
public class Atletas{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String[][] atleta=new String[5][3];
        double[] tiempos=new double[5];
        for (int i = 0; i < 5; i++) {
            System.out.println("Atleta " + (i + 1) + ":");
            System.out.print("Nombre: ");
            atleta[i][0]=sc.next();
            System.out.print("Especialidad (100m/200m/400m/etc): ");
            atleta[i][1]=sc.next();
            System.out.print("Tiempo (s): ");
            tiempos[i] = sc.nextDouble();
        }
        System.out.println("Registro de atletas:");
        System.out.println("Nombre\tEspecialidad\tTiempo");
        for (int i = 0; i < 5; i++) {
            System.out.println(atleta[i][0] + "\t" + atleta[i][1] + "\t\t" + tiempos[i]);
        }
        int mejor = 0;
        for (int i = 1; i < 5; i++) {
            if (tiempos[i] < tiempos[mejor]) mejor = i;
        }
        System.out.println("El atleta con mejor tiempo es: " + atleta[mejor][0] +
                           " con " + tiempos[mejor] + " segundos.");
    }
}
