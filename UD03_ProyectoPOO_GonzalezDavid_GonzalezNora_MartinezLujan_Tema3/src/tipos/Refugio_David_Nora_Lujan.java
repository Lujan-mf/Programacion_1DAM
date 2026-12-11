package tipos;

import java.util.ArrayList;
import java.util.List;

import tipos.Mascota;

public class Refugio_David_Nora_Lujan {

	private String id;
	private List<Mascota> mascotas;

	public Refugio_David_Nora_Lujan(String id) {
		this.id = id;
		this.mascotas = new ArrayList<Mascota>();
		if (id == null) {
			throw new IllegalArgumentException("ID nulo.");
		}
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public List<Mascota> getMascotas() {
		return mascotas;
	}

	public void setMascotas(List<Mascota> mascotas) {
		this.mascotas = mascotas;
	}

	public Mascota buscarId(String id) {
		Mascota res = null;
		for (Mascota mascota : mascotas) {
			if (mascota.getId().equals(id)) {
				res = mascota;
			}
		}
		return res;
	}

	public void agregar(Mascota obj) {

		Boolean res = true;

		for (int i = 0; i < this.mascotas.size(); i++) {

			if (this.mascotas.get(i).equals(obj)) {

				res = false;

				break;

			}

		}

		if (res) {

			mascotas.add(obj);

		}

		System.out.println(res);

	}

	public boolean idEliminado(String id) {
		boolean res = false;
		Mascota encontrada = buscarId(id);
		if (encontrada != null) {
			mascotas.remove(encontrada);
			res = true;
		}

		return res;
	}

	public Integer contarElementos() {
		Integer contador = 0;
		for (Mascota mascota : mascotas) {
			contador++;
		}
		return contador;

	}

	public List<Mascota> filtrarPor(Raza si) {
		List<Mascota> res = new ArrayList<Mascota>();

		for (int i = 0; i < this.mascotas.size(); i++) {

			if (this.mascotas.get(i).getRaza().equals(si)) {

				res.add(mascotas.get(i));

			}
		}
		return res;
	}

	public Mascota obtenerMayor() {
		int mayor = 0;
		Mascota si = null;
		for (Mascota mascota : mascotas) {
			if (mascota.calcularEdad() > mayor && mascota.calcularEdad() != 0) {
				si = mascota;
				mayor = mascota.calcularEdad();
			}
		}
		return si;

	}

	public Double calcularMedia() {
		double total = 0;
		double edad = 0;
		double media = 0;
		for (Mascota mascota : mascotas) {
			if (edad == 0) {
				media = 0.0;
			}
			edad += mascota.calcularEdad();
			total++;

		}
		media = edad / total;
		return media;

	}

	public Boolean compatible(Mascota mas1, Mascota mas2, Integer edad) {
		Boolean res = false;

		if (mas1.getRaza().equals(mas2.getRaza()) && mas1.calcularEdad() > edad && mas2.calcularEdad() > edad) {
			res = true;
		}
		return res;
	}
	
	
	//Boolean casi creciente
	
	public  Boolean esCasiCreciente(List<Mascota> mascotas) {
		boolean res = true;
		Integer rupturas=0;
		if (mascotas.size()>=2) {
			for (int i = 1; i < mascotas.size(); i++) {
				Mascota e = mascotas.get(i);
				Mascota anterior = mascotas.get(i - 1);
				if (e.calcularEdad() <= anterior.calcularEdad()) {
					rupturas++;
//					No es obligatorio pero sería lo más correcto añadir esto que está comentado
//					ya que si hay más de una ruptura para qué vamos a continuar.
//					if (rupturas>1) {
//						break;
//					}
				}
			} 
			if (rupturas>1) {
				res = false;
			}
		}
		return res;
	}

	@Override
	public String toString() {
		return "Refugio_David_Nora_Lujan [id=" + id + ", mascotas=" + mascotas + "]";
	}

}
