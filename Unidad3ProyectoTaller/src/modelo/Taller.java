package modelo;

import java.util.ArrayList;
import java.util.List;

public class Taller {
    private final String nombre;
    private final List<Coche> coches;

    public Taller(String nombre) {
        this.nombre = nombre;
        this.coches = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public List<Coche> getCoches() {
        return new ArrayList<>(coches);
    }

    public boolean agregarCoche(Coche coche) {
        boolean agregado = false;
        if (coche != null && !coches.contains(coche)
                && buscarCoche(coche.getMatricula()) == null) {
            agregado = coches.add(coche);
        }
        return agregado;
    }

    public int getNumeroCoches() {
        return coches.size();
    }

    public double getCosteTotal() {
        double total = 0;
        for (Coche coche : coches) {
            total += coche.getCosteReparacion();
        }
        return total;
    }

    public Coche buscarCoche(String matricula) {
        Coche encontrado = null;
        String codigo = matricula.trim().toUpperCase();

        for (int i = 0; i < coches.size(); i++) {
            Coche coche = coches.get(i);
            if (coche.getMatricula().equals(codigo)) {
                encontrado = coche;
                break;
            }
        }
        return encontrado;
    }

    public boolean eliminarCoche(String matricula) {
        Coche coche = buscarCoche(matricula);
        boolean eliminado = false;
        if (coche != null) {
            eliminado = coches.remove(coche);
        }
        return eliminado;
    }

    public List<Coche> getCochesConMasKilometros(int limite) {
        List<Coche> resultado = new ArrayList<>();
        for (Coche coche : coches) {
            if (coche.getKilometros() > limite) {
                resultado.add(coche);
            }
        }
        return resultado;
    }

    public double getCosteMedio() {
        double media = 0;
        if (!coches.isEmpty()) {
            media = getCosteTotal() / getNumeroCoches();
        }
        return media;
    }

    public Coche getCocheMasCaro() {
        Coche masCaro = null;
        for (Coche coche : coches) {
            if (masCaro == null || coche.getCosteReparacion()
                    > masCaro.getCosteReparacion()) {
                masCaro = coche;
            }
        }
        return masCaro;
    }

    public double getCosteTotalConIva() {
        return getCosteTotal() * 1.21;
    }

    /*
     * UD2, ejercicio 5: solución equivalente del examen.
     * Trabajábamos directamente con números.
     *
     * public static Boolean esCasiCreciente(List<Integer> datos) {
     *     int cont= 0;
           boolean res=true;
     *     for (int i = 1; i < datos.size(); i++) {
     *         if (datos.get(i) <= datos.get(i - 1)) {
     *             cont++;
     *             if (cont > 1) {
                       res=false;
     *                 break;
     *             }
     *         }
     *     }
     *     return res;
     * }
     */

    // UD3: trabajamos con objetos Coche y sus getters.
    public boolean esCosteCasiCreciente() {
        int rupturas = 0;
        boolean res=true;
        for (int i = 1; i < coches.size(); i++) {
            if (coches.get(i).getCosteReparacion()
                    <= coches.get(i - 1).getCosteReparacion()) {
                rupturas++;
                if (rupturas == 2) {
                    break;
                }
            }
        }
        return rupturas <= 1;
    }

    @Override
    public String toString() {
        StringBuilder texto = new StringBuilder(nombre);
        for (Coche coche : coches) {
            texto.append("\n").append(coche);
        }
        return texto.toString();
    }

    
    
//    Clasificación del mantenimiento (relacionado con el ejercicio 1 de la UD2). 
//    clasificarMantenimiento(String matricula): busca el coche por matrícula. Devuelve 
//    "NO_ENCONTRADO" si no existe; "URGENTE" si su coste de reparación es de al menos 500 € 
//    o tiene al menos 200 000 km; "REVISION" si no es urgente y tiene al menos 100 000 km o un 
//    coste de al menos 200 €; "NORMAL" en cualquier otro caso. Supón que la matrícula no es null. 
//    Ejemplo: 150 000 km y 100 € → REVISION; 50 000 km y 500 € → URGENTE. 

    // TODO 1: clasificar el estado de mantenimiento.
    public String clasificarMantenimiento(String matricula) {
        for (Coche coche : coches) {
        	if (coche.getMatricula().equals(matricula)) {
                double coste = coche.getCosteReparacion();
                int km = coche.getKilometros();

                if (coste >= 500 || km >= 200000) {
                    return "URGENTE";
                } else if (km >= 100000 || coste >= 200) {
                    return "REVISION";
                } else {
                    return "NORMAL";
                }
            }
        }

        return "NO_ENCONTRADO";
		}
    

    
    
//    2. Informe gráfico de reparaciones (relacionado con el ejercicio 2). imprimirGraficoCostes(int eurosPorAsterisco): 
//    	imprime una fila por coche, comenzando por su matrícula, seguida de un asterisco por cada tramo completo de 
//    	eurosPorAsterisco euros de coste. Utiliza bucles anidados; el parámetro es positivo. Con costes 120, 80 y 300 y escala 100,
//    	las tres filas contienen respectivamente 1, 0 y 3 asteriscos. Si el taller está vacío no imprime nada.
    // TODO 2: imprimir el informe gráfico de reparaciones.
    public void imprimirGraficoCostes(int eurosPorAsterisco) {
    	for (Coche coche : coches) {
            System.out.print(coche.getMatricula() + ": ");

            int numAsteriscos = (int) (coche.getCosteReparacion() / eurosPorAsterisco);
            for (int i = 0; i < numAsteriscos; i++) {
                System.out.print("*");
            }

            System.out.println();
        }
        
    }

    
    
    
//    3. Primera revisión pendiente (relacionado con el ejercicio 3). primeroPendienteRevision(int intervalo, int margen):
//    	las revisiones se realizan cada intervalo kilómetros. Busca el primer coche, en orden de inserción, que esté a una 
//    	distancia menor o igual que margen de su siguiente revisión. Si su kilometraje es un múltiplo del intervalo, la distancia 
//    	es 0. Supón intervalo positivo y 0 ≤ margen < intervalo. Devuelve el objeto encontrado o null. Ejemplo: 
//    		kilómetros [12 000, 19 500, 29 900], intervalo 10 000 y margen 500 → segundo coche. Practica búsqueda, módulo y break.
    // TODO 3: localizar el primer coche con revisión pendiente.
    public Coche primeroPendienteRevision(int intervalo, int margen) {
		Coche res = null;
		for (Coche coche : coches) {
			int faltaParaRevision = intervalo - coche.getKilometros()%intervalo;
			if (faltaParaRevision<=margen) {
				res = coche;
				break;
			}
		}
		return res;
	}
    
    
    
//    4. Presupuesto recursivo (relacionado con el ejercicio 4). getCosteTotalRecursivo(): 
//    	calcula la suma de los costes de reparación sin utilizar bucles. Crea un método 
//    	auxiliar recursivo con un índice: al llegar al final de la lista, la suma restante es 0;
//    en otro caso, suma el coste del coche actual y el resultado de la llamada para el índice siguiente. 
//    Con costes [120, 80, 300] devuelve 500. Un taller vacío devuelve 0.
    // TODO 4: calcular el presupuesto de forma recursiva.
    public double getCosteTotalRecursivo() {
    	return auxiliar(coches.size()-1);
	}
	

	private double auxiliar(int i) {
		double res;
		if (i==0) {
			res=coches.get(0).getCosteReparacion();
		} else {
			res=coches.get(i).getCosteReparacion() + auxiliar(i-1);
		}
		return res;
    }

    
    
//    5. Grupo de reparaciones (relacionado con el ejercicio 6). primeraVentanaObjetivo(int longitud, double objetivo): 
//    	devuelve la posición de inicio del primer grupo de longitud coches consecutivos cuya suma de costes alcance o supere 
//    	el objetivo. Si no existe, devuelve -1. Supón que longitud está entre 1 y el tamaño de la lista. Ejemplo: costes [200, 100, 500, 300, 200], 
//    	longitud 3 y objetivo 900 → 1. No ordenes la lista.
    // TODO 5: buscar un grupo consecutivo de reparaciones.
    public int primeraVentanaObjetivo(int longitud, double objetivo) {
    	for (int i = 0; i <= coches.size() - longitud; i++) {
            double suma = 0;
            for (int j = i; j < i + longitud; j++) {
                suma += coches.get(j).getCosteReparacion();
            }

            if (suma >= objetivo) {
                return i;
            }
        }

        return -1;
    }

    
    
//    6. Alternating repair costs (relacionado con el ejercicio 7, inglés). alternatesRepairCost(double threshold): 
//    	check whether consecutive cars alternate between low-cost repairs (cost < threshold) and high-cost repairs (cost >= threshold). 
//    	Return true for an empty list or a list with one car. Use English variable names. Example: costs [80, 300, 120, 500], threshold 200 → true; [80, 120, 300] → false.
//    
    // TODO 6: comprobar la alternancia de cargas de trabajo.
    public boolean alternatesRepairCost(double threshold) {
    	if (coches.size() <= 1) {
            return true;
        }

        for (int i = 0; i < coches.size() - 1; i++) {
            boolean isCurrentLow = coches.get(i).getCosteReparacion() < threshold;
            boolean isNextLow = coches.get(i + 1).getCosteReparacion() < threshold;

            // Si ambos son de bajo coste o ambos son de alto coste, no alternan
            if (isCurrentLow == isNextLow) {
                return false;
            }
        }

        return true;
    }
}