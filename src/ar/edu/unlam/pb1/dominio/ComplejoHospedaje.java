package ar.edu.unlam.pb1.dominio;

import ar.edu.unlam.pb1.interfaz.formato.FormatoColorEmojis;

public class ComplejoHospedaje {

	// Atributos privados
	private String nombreComplejo;
	private String seleccionAlojada;
	private MiembroDelegacion[][] habitacionesOcupadas; // Pasa a ser una MATRIZ
	private int cantidadMiembros;
	private int capacidadMaximaHabitaciones;
	private final int MAX_PERSONAS_POR_HABITACION = 3; // Limite de la mejora (Más de 1 persona por habitación.)

	// Constructor de la clase
	public ComplejoHospedaje(String nombreComplejo, String seleccionAlojada, int capacidadMaximaHabitaciones) {
		this.nombreComplejo = nombreComplejo;
		this.seleccionAlojada = seleccionAlojada;
		this.capacidadMaximaHabitaciones = capacidadMaximaHabitaciones;

		// Inicializamos la Matriz: filas= habitaciones del hotel; columnas=
		// camas/lugares dentro de una habitación.
		this.habitacionesOcupadas = new MiembroDelegacion[capacidadMaximaHabitaciones][MAX_PERSONAS_POR_HABITACION];
		this.cantidadMiembros = 0;
	}

	// Metodos
	public boolean hospedarMiembro(MiembroDelegacion nuevoMiembroDelegacion) {
		boolean miembroHospedado = false;

		for (int f = 0; f < this.habitacionesOcupadas.length; f++) {
			// en un segundo for recorremos las camas de esa habitación (columnas)
			for (int c = 0; c < MAX_PERSONAS_POR_HABITACION; c++) {
				// Si encuentra un lugar libre y todavía no lo hospedó
				if (this.habitacionesOcupadas[f][c] == null && !miembroHospedado) {
					this.habitacionesOcupadas[f][c] = nuevoMiembroDelegacion; // En esa habitacion (fila) y en esa
																				// cama/lugar (columna) se hospeda un
																				// miembro
					this.cantidadMiembros++;
					miembroHospedado = true;
				}
			}
		}
		return miembroHospedado;
	}

	public double calcularPorcentajeOcupacion() {
		double porcentajeOcupacion = 0;

		if (this.capacidadMaximaHabitaciones > 0) {
			// La capacidad total ahora es el triple de las habitaciones contratadas
			int capacidadTotalPersonas = this.capacidadMaximaHabitaciones * MAX_PERSONAS_POR_HABITACION;
			porcentajeOcupacion = (double) (this.cantidadMiembros * 100) / capacidadTotalPersonas;
		}
		return porcentajeOcupacion;
	}

	// Getters necesarios para el funcionamiento del sistema
	public String getNombreComplejo() {
		return nombreComplejo;
	}

	public String getSeleccionAlojada() {
		return seleccionAlojada;
	}

	public int getCapacidadMaximaHabitaciones() {
		return capacidadMaximaHabitaciones;
	}

	@Override
	public String toString() {
		return "\n" + FormatoColorEmojis.AMARILLO + FormatoColorEmojis.HOTEL + "Nombre del Complejo: "
				+ FormatoColorEmojis.RESET + nombreComplejo + "\n" + FormatoColorEmojis.AMARILLO
				+ FormatoColorEmojis.SELECCION + "Selección alojada: " + FormatoColorEmojis.RESET + seleccionAlojada
				+ "\n" + FormatoColorEmojis.AMARILLO + FormatoColorEmojis.MIEMBRO + "Cantidad de miembros: "
				+ FormatoColorEmojis.RESET + cantidadMiembros + "\n" + FormatoColorEmojis.AMARILLO
				+ FormatoColorEmojis.NUMERO + "Capacidad máxima de habitaciones: " + FormatoColorEmojis.RESET
				+ capacidadMaximaHabitaciones + " (Capacidad total: "
				+ (capacidadMaximaHabitaciones * MAX_PERSONAS_POR_HABITACION) + " personas)";
	}
}
