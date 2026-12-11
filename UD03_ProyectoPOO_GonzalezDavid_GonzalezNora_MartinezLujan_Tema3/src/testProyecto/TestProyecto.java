package testProyecto;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import tipos.Color;
import tipos.Estado;
import tipos.Mascota;
import tipos.Raza;
import tipos.Refugio_David_Nora_Lujan;


public class TestProyecto {

	public static void main(String[] args) {
		Mascota m1 =new Mascota("Nora",Raza.CHIHUAHUA, LocalDateTime.of(LocalDate.of(2020, 10, 5), LocalTime.of(0, 0) ), Color.ROSA , Estado.VIVE_DEBAJO_DE_UN_PUENTE,0.00);
		Mascota m2 =new Mascota("Luján",Raza.CHIHUAHUA, LocalDateTime.of(LocalDate.of(2023, 10, 5), LocalTime.of(0, 0) ) , Color.MARRON, Estado.VIVE_DEBAJO_DE_UN_PUENTE, 0.01);
		Mascota m3 =new Mascota("David",Raza.CHIHUAHUA, LocalDateTime.of(LocalDate.of(2025, 07, 5), LocalTime.of(0, 0) ), Color.ROSA, Estado.ADOPTADO, 5.00);
		Mascota m4 =new Mascota("Juan Andrés", Raza.LABRADOR, LocalDateTime.of(LocalDate.of(2019, 07, 5), LocalTime.of(0, 0)), Color.ROSA, Estado.ADOPTADO, 2.00);
		

	
		
		
	
		
		Refugio_David_Nora_Lujan a = new Refugio_David_Nora_Lujan("Refugio");
		a.agregar(m1); a.agregar(m2); a.agregar(m3); a.agregar(m4);
		
		System.out.println("----------------------Eliminamos a Juan Andres? (MASCOTA)---------------------------");

		System.out.println(a.idEliminado("Juan Andrés"));
		System.out.println("---------------------------Los animales que hay-------------------------------------");
		
		System.out.println(a.contarElementos());
		System.out.println("-------------------------------Todos los animales-----------------------------------");
		System.out.println(a);
		System.out.println();
		System.out.println("------------------------------------IGUALES-----------------------------------------");
		System.out.println(a.filtrarPor(Raza.CHIHUAHUA));
		System.out.println("-----------------------------------Mayor_Edad---------------------------------------");
		System.out.println(a.obtenerMayor());
		System.out.println("---------------------------------Calcula Media Edad---------------------------------");
		System.out.println(a.calcularMedia());
		System.out.println("-----------------------------Compattible/Mayor que 1--------------------------------");
		System.out.println(a.compatible(m1,m2,6));
		System.out.println("---------------------------------------Edad-----------------------------------------");
		System.out.println(a.esCasiCreciente(a.getMascotas()));
		
		
		
	}
}
