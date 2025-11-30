public class Sueldos{
    public static void main(String args[]){
        // Datos ya dados en el problema
        String[] empleados = {"Marcos", "Matilde", "Paty", "Javier"};
        double[][] sueldos = {
            {540, 540, 760},
            {200, 220, 250},
            {760, 760, 760},
            {605, 799, 810}
        };

        double mayorAcumulado = 0;
        String mejorEmpleado = "";
        double totalGeneral = 0;

        for (int i = 0; i < 4; i++) { // Recorre empleados
            double acumuladoEmpleado = 0;
            for (int j = 0; j < 3; j++) { // Recorre meses
                acumuladoEmpleado += sueldos[i][j];
            }
            
            System.out.println("Empleado " + empleados[i] + " ganó: " + acumuladoEmpleado);
            totalGeneral += acumuladoEmpleado;

            if (acumuladoEmpleado > mayorAcumulado) {
                mayorAcumulado = acumuladoEmpleado;
                mejorEmpleado = empleados[i];
            }
        }

        System.out.println("Total pagado a todos: " + totalGeneral);
        System.out.println("Empleado con mayores ingresos: " + mejorEmpleado);
    }
}