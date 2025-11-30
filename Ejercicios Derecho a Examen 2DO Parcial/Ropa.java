import java.util.Scanner;
public class Ropa{
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        String[][] ropa = new String[3][3];
        for (int i = 0; i < 3; i++) {
            System.out.println("Artículo " + (i + 1));
            System.out.print("Nombre (Camisa/Zapato/Pantalón): ");
            ropa[i][0]=sc.next();
            System.out.print("Talla: ");
            ropa[i][1]=sc.next();
            System.out.print("Color: ");
            ropa[i][2]=sc.next();
        }
        System.out.println("Artículo\tTalla\tColor");
        for (int i = 0; i < 3; i++) {
            System.out.println(ropa[i][0] + "\t\t" + ropa[i][1] + "\t" + ropa[i][2]);
        }
    }
}