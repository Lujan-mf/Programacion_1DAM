package test;
import modelo.Coche;
import modelo.Taller;

public class Test {
    public static void main(String[] args) {
        Taller taller = new Taller("Taller Nervión");
        Coche a = new Coche("1234ABC", "Seat Ibiza", 90000, 120);
        Coche b = new Coche("2345BCD", "Renault Clio", 40000, 80);
        Coche c = new Coche("3456CDE", "Dacia Duster", 150000, 300);
        taller.agregarCoche(a);
        taller.agregarCoche(b);
        taller.agregarCoche(c);
        Coche repetido = new Coche("1234abc", "Otro modelo");

        System.out.println(a == repetido); // false
        System.out.println(a.equals(repetido)); // true
        System.out.println(taller.agregarCoche(repetido)); // false
        System.out.println(taller.getNumeroCoches()); // 3
        System.out.println(taller.getCosteTotal()); // 500.0
        System.out.println(taller.getCosteMedio());
        System.out.println(taller.getCocheMasCaro());
        System.out.println(taller.buscarCoche("2345bcd"));
        System.out.println(taller.esCosteCasiCreciente()); // true
        System.out.println(taller);
        
        System.out.println("------------------Ejercicio 1---------------------------");
        System.out.println(taller.clasificarMantenimiento(null));
        System.out.println(taller.clasificarMantenimiento("1234ABC"));
        System.out.println(taller.clasificarMantenimiento("2345BCD"));
        System.out.println(taller.clasificarMantenimiento("3456CDE"));
        
        
        System.out.println("------------------Ejercicio 2---------------------------");
        taller.imprimirGraficoCostes(100);
        
        
        System.out.println("------------------Ejercicio 3---------------------------");
        System.out.println(taller.primeroPendienteRevision(10000, 500));
        System.out.println(taller.primeroPendienteRevision(19000, 500));
        
        System.out.println("------------------Ejercicio 4---------------------------");
        System.out.println(taller.getCosteTotalRecursivo());
        
        System.out.println("------------------Ejercicio 5---------------------------");
        System.out.println(taller.primeraVentanaObjetivo(3, 900));
        System.out.println(taller.primeraVentanaObjetivo(1, 200));
        
        System.out.println("------------------Ejercicio 6---------------------------");
        System.out.println(taller.alternatesRepairCost(80));
        System.out.println(taller.alternatesRepairCost(200));
        System.out.println(taller.alternatesRepairCost(20));
        
    }
}
