package ar.edu.unlam.pb1.dominio;

import java.util.Random;

import ar.edu.unlam.pb1.dominio.enums.RolDelegacion;

public class GestionAlojamientosMundial {
	private ComplejoHospedaje[] inventarioComplejos;
	private int cantidadComplejos = 0;

	public GestionAlojamientosMundial(int maxComplejos) {
		this.inventarioComplejos = new ComplejoHospedaje[maxComplejos];
	}

//----------Metodo publico para registrar un nuevo complejo / solicito la cantidad-----------
	public boolean registrarComplejo(String nombre, String seleccion, int capacidadMax) {

		int posicion = 0;
		boolean seRegistro = false;

		// Mientras no se registre ni se supere el maximo del array, se seguira buscando
		// un lugar vacio en el inventario para guardar el nuevo complejo
		while (!seRegistro && posicion < this.inventarioComplejos.length) {
			// Si encuentra lugar vacio, se guarda el nuevo complejo
			if (this.inventarioComplejos[posicion] == null) {
				this.inventarioComplejos[posicion] = new ComplejoHospedaje(nombre, seleccion, capacidadMax);
				seRegistro = true;
				this.cantidadComplejos++;
			}
			// se incrementa la posicion para la siguiente vuelta
			posicion++;
		}
		return seRegistro;
	}

	// cree este metodo para poder hospedar un miembro / se comunica con la interfaz
	// y con complejoHospedaje()
	public boolean hospedarUnMiembroEnUnComplejo(String seleccion, int credencial, String nombre, RolDelegacion rol) {
		boolean seHospedo = false;
		ComplejoHospedaje complejoBuscado = buscarComplejoPorSeleccion(seleccion);
		if (complejoBuscado != null) {
			MiembroDelegacion miembro = new MiembroDelegacion(credencial, nombre, rol);
			seHospedo = complejoBuscado.hospedarMiembro(miembro);
		}

		return seHospedo;
	}

	public ComplejoHospedaje buscarComplejoPorSeleccion(String nombreSeleccion) {
		// Creo una variable de tipo ComplejoHospedaje para almacenar el complejo
		// buscado
		ComplejoHospedaje complejoBuscado = null;
		int posicion = 0;

		// Uso un while para buscar. Al tener cantidadComplejos, no necesito recorrer
		// todo el array ni validar las posiciones vacias
		while (posicion < this.cantidadComplejos && complejoBuscado == null) {

			// Verifico que el nombre de la seleccion que ingreso el usuario coincida con el
			// de la posicion y asi poder almacenar el valor de esa posicion en la variable
			// creada anteriormente.
			if (this.inventarioComplejos[posicion] != null
					&& this.inventarioComplejos[posicion].getSeleccionAlojada().equalsIgnoreCase(nombreSeleccion)) {

				complejoBuscado = this.inventarioComplejos[posicion];
			}

			posicion++;
		}
		return complejoBuscado;
	}

	public ComplejoHospedaje obtenerComplejoMasSaturado() {

		ComplejoHospedaje complejoMasSaturado = null;

		for (int i = 0; i < this.cantidadComplejos; i++) {

			// este metodo verifica que la pocision no este vacia,y que la variable creada
			// sea null O que el porcentaje de la posicion actual sea mayor al de la
			// variable creada
			if (this.inventarioComplejos[i] != null && (complejoMasSaturado == null || this.inventarioComplejos[i]
					.calcularPorcentajeOcupacion() > complejoMasSaturado.calcularPorcentajeOcupacion())) {

				complejoMasSaturado = this.inventarioComplejos[i];
			}
		}
		// Devuelve el complejo con mayor saturacion, dependiendo si cumple con la
		// condicion
		return complejoMasSaturado;
	}

	public ComplejoHospedaje[] ordenarComplejosPorCapacidadDescendente() {

		ComplejoHospedaje auxiliar = null;

		for (int i = 0; i < this.cantidadComplejos - 1; i++) {

			for (int j = 0; j < this.cantidadComplejos - 1 - i; j++) {

				if (this.inventarioComplejos[j] != null && this.inventarioComplejos[j + 1] != null
						&& this.inventarioComplejos[j]
								.getCapacidadMaximaHabitaciones() < this.inventarioComplejos[j + 1]
										.getCapacidadMaximaHabitaciones()) {

					auxiliar = this.inventarioComplejos[j];

					this.inventarioComplejos[j] = this.inventarioComplejos[j + 1];

					this.inventarioComplejos[j + 1] = auxiliar;
				}
			}
		}

		return this.inventarioComplejos;
	}

	@Override
	public String toString() {

		String mostrarDetalles = "";

		for (int i = 0; i < this.inventarioComplejos.length; i++) {

			if (this.inventarioComplejos[i] != null) {
				mostrarDetalles += this.inventarioComplejos[i].toString() + "\n";
			}

		}

		return mostrarDetalles;
	}

	public void cargarDatosDePrueba() {

		Random random = new Random();

		for (int i = 0; i < cantidadComplejos; i++) {

			// Capacidad total de personas = habitaciones * 3
			int capacidad = inventarioComplejos[i].getCapacidadMaximaHabitaciones() * 3;

			int cantidad;

			// Si la capacidad es menor a 20, se llena completo.
			// Si no, se genera un número aleatorio entre 20 y la capacidad.
			if (capacidad <= 20) {
				cantidad = capacidad;
			} else {
				cantidad = random.nextInt(capacidad - 20 + 1) + 20;
			}

			for (int j = 0; j < cantidad; j++) {

				MiembroDelegacion miembro = new MiembroDelegacion(i * 100 + j, "Jugador " + (j + 1),
						RolDelegacion.JUGADOR);

				inventarioComplejos[i].hospedarMiembro(miembro);
			}
		}
	}

}
