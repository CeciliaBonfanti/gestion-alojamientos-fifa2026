package ar.edu.unlam.pb1.interfaz;

import java.util.Scanner;

import ar.edu.unlam.pb1.dominio.ComplejoHospedaje;
import ar.edu.unlam.pb1.dominio.GestionAlojamientosMundial;
import ar.edu.unlam.pb1.dominio.enums.RolDelegacion;
import ar.edu.unlam.pb1.interfaz.enums.MenuPrincipal;
import ar.edu.unlam.pb1.interfaz.formato.FormatoColorEmojis;

public class InterfazAlojamientoDelegacion {

	private static Scanner teclado = new Scanner(System.in);

	private static GestionAlojamientosMundial gestionComplejos; // declarado como atributo estatico para que todos los
																// metodos privados puedan acceder a él.

	public static void main(String[] args) {

		mostrarPorPantalla(FormatoColorEmojis.CELESTE + FormatoColorEmojis.FUTBOL + FormatoColorEmojis.TROFEO
				+ "----¡BIENVENIDO AL SISTEMA DE ALOJAMIENTOS DE DELEGACIONES DEL MUNDIAL 2026-FIFA!----"
				+ FormatoColorEmojis.TROFEO + FormatoColorEmojis.FUTBOL + FormatoColorEmojis.RESET);

		int maxComplejos = ingreseEntero("\n" + FormatoColorEmojis.HOTEL + "Ingrese la cantidad máxima de complejos:");

		gestionComplejos = new GestionAlojamientosMundial(maxComplejos); // gestion de complejos instanciada

		MenuPrincipal menuOpcion = null;
		do {

			menuOpcion = ingresarOpcionDelMenuPrincipal();

			switch (menuOpcion) {

			case REGISTRAR_UN_NUEVO_COMPLEJO_DE_HOSPEDAJE:
				registrarUnNuevoComplejoDeHospedaje();
				break;

			case HOSPEDAR_UN_MIEMBRO_DE_DELEGACION_EN_UN_COMPLEJO:
				hospedarUnMiembroDeDelegacionEnUnComplejo();
				break;

			case CONSULTAR_PORCENTAJE_DE_OCUPACION_DE_UN_COMPLEJO:
				consultarPorcentajeDeOcupacionDeUnComplejo();
				break;

			case DETERMINAR_EL_COMPLEJO_CON_MAYOR_NIVEL_DE_OCUPACION:
				determinarElComplejoConMayorNivelDeOcupacion();
				break;

			case MOSTRAR_COMPLEJOS:
				mostrarComplejos();
				break;

			case MOSTRAR_COMPLEJOS_ORDENADOS_POR_CAPACIDAD:
				mostrarComplejosOrdenadosDescendentePorCapacidad();
				break;

			case SALIR:
				mostrarPorPantalla(FormatoColorEmojis.AZUL + FormatoColorEmojis.SALUDO
						+ "Gracias por utilizar el sistema de Gestión de Alojamientos del Mundial. "
						+ FormatoColorEmojis.RESET);
				break;
			}

		} while (!menuOpcion.equals(MenuPrincipal.SALIR));

		teclado.close();
	}

//-------------------------Método registrar un nuevo complejo de hospedaje-------------------------

	// Modifique este metodo para que se cree el objeto en la gestion y que la
	// interfaz no este tan sobrecargada
	private static void registrarUnNuevoComplejoDeHospedaje() {

		String nombre = ingreseString("\n" + FormatoColorEmojis.LISTA + "Ingrese el nombre del complejo:");
		String seleccion = ingreseString(FormatoColorEmojis.SELECCION + "Ingrese la seleccion alojada:");
		int capacidadMax = ingreseEntero(FormatoColorEmojis.NUMERO + "Ingrese la capacidad maxima de habitaciones:");

		boolean seRegistro = gestionComplejos.registrarComplejo(nombre, seleccion, capacidadMax);

		/*
		 * EL CODIGO ANSI Y DE EMOJIS NO FUNCIONA EN EL TERNARIO
		 * mostrarPorPantalla(seRegistro ?
		 * "Se registró correctamente el nuevo complejo de hospedaje." :
		 * "Lo siento, no se pudo registrar correctamente el nuevo complejo de hospedaje."
		 * );
		 */
		if (seRegistro) {
			mostrarPorPantalla(FormatoColorEmojis.VERDE + FormatoColorEmojis.EXITO
					+ "Se registró correctamente el nuevo complejo de hospedaje." + FormatoColorEmojis.RESET);
		} else {
			mostrarPorPantalla(FormatoColorEmojis.ROJO + FormatoColorEmojis.ERROR
					+ "Lo siento, no se pudo registrar correctamente el nuevo complejo de hospedaje."
					+ FormatoColorEmojis.RESET);
		}

	}

// ------------------------Método hospedar miembro de delegacion en un complejo-------------------------------

	// saque toda la logica de este metodo para dividir responsabilidades. la logica
	// tiene que estar en la clase gestion. la interfaz no se tiene que comunicar
	// con las otras clases salvo con la gesion.
	private static void hospedarUnMiembroDeDelegacionEnUnComplejo() {

		String seleccion = ingreseString("\n" + FormatoColorEmojis.SELECCION + "Ingrese el nombre de la seleccion:");
		ComplejoHospedaje seleccionEncontrada = gestionComplejos.buscarComplejoPorSeleccion(seleccion);
		// valido el nombre de la seleccion ingresada para que no pida los datos si no
		// fue registrada dicha seleccion
		if (seleccionEncontrada != null) {
			int credencialId = ingreseEntero(FormatoColorEmojis.NUMERO + "Ingrese el numero de su credencial:");
			String nombre = ingreseString(FormatoColorEmojis.MIEMBRO + "Ingrese su nombre:");
			RolDelegacion rol = ingresarRolDelegacion();

			boolean seHospedo = gestionComplejos.hospedarUnMiembroEnUnComplejo(seleccion, credencialId, nombre, rol);

			/*
			 * Nuevamente cambiamos el condicional ternario por el if clásico
			 * mostrarPorPantalla(seHospedo ? "\n¡El miembro fue hospedado correctamente!" :
			 * "ERROR. No hay capacidad disponible en el complejo."); }else {
			 * mostrarPorPantalla("ERROR. Seleccion no encontrada");
			 */
			if (seHospedo) {
				mostrarPorPantalla(FormatoColorEmojis.VERDE + FormatoColorEmojis.EXITO
						+ "¡El miembro fue hospedado correctamente!" + FormatoColorEmojis.RESET);
			} else {
				mostrarPorPantalla(FormatoColorEmojis.ROJO + FormatoColorEmojis.ERROR
						+ "ERROR. No hay capacidad disponible en el complejo." + FormatoColorEmojis.RESET);
			}

		} else {
			mostrarPorPantalla(FormatoColorEmojis.ROJO + FormatoColorEmojis.ERROR + "ERROR. Seleccion no encontrada"
					+ FormatoColorEmojis.RESET);
		}
	}

// ------------------------Método consultar porcentaje de ocupacion de un complejo-------------------------------

	private static void consultarPorcentajeDeOcupacionDeUnComplejo() {

		String seleccion = ingreseString(FormatoColorEmojis.SELECCION + "Ingrese el nombre de la seleccion:");
		ComplejoHospedaje buscarComplejo = gestionComplejos.buscarComplejoPorSeleccion(seleccion);
		if (buscarComplejo != null) {
			double porcentajeDeOcupacion = buscarComplejo.calcularPorcentajeOcupacion();
			mostrarPorPantalla(FormatoColorEmojis.AMARILLO + FormatoColorEmojis.ESTADISTICA
					+ "El porcentaje de ocupación es: " + porcentajeDeOcupacion + "%." + FormatoColorEmojis.RESET);
		} else {
			mostrarPorPantalla(FormatoColorEmojis.ROJO + FormatoColorEmojis.ERROR
					+ "Lo siento, no se pudo encontrar el complejo de la seleccion." + FormatoColorEmojis.RESET);
		}
	}

//---------------Método determinar el complejo con mayor nivel de ocupación------------------

	private static void determinarElComplejoConMayorNivelDeOcupacion() {

		ComplejoHospedaje complejoConMayorOcupacion = null;

		complejoConMayorOcupacion = gestionComplejos.obtenerComplejoMasSaturado();

		if (complejoConMayorOcupacion != null) {
			mostrarPorPantalla(
					FormatoColorEmojis.AMARILLO + FormatoColorEmojis.FUEGO + "Complejo con mayor nivel de ocupación: "
							+ FormatoColorEmojis.RESET + complejoConMayorOcupacion.toString());
		} else {
			mostrarPorPantalla(FormatoColorEmojis.ROJO + FormatoColorEmojis.ERROR
					+ "Lo siento, no se encontró el complejo." + FormatoColorEmojis.RESET);
		}
	}

// -------------Método para mostrar los complejos ordenados desendiente segun la capacidad---------------

	private static void mostrarComplejosOrdenadosDescendentePorCapacidad() {

		ComplejoHospedaje[] complejosOrdenados = gestionComplejos.ordenarComplejosPorCapacidadDescendente();

		mostrarPorPantalla(
				FormatoColorEmojis.HOTEL + "===== COMPLEJOS ORDENADOS POR CAPACIDAD =====" + FormatoColorEmojis.RESET);

		for (int i = 0; i < complejosOrdenados.length; i++) {

			if (complejosOrdenados[i] != null) {

				mostrarPorPantalla(complejosOrdenados[i].toString());
			}
		}
	}

	private static void mostrarComplejos() {

		mostrarPorPantalla(FormatoColorEmojis.HOTEL + "===== COMPLEJOS =====" + FormatoColorEmojis.RESET);

		mostrarPorPantalla(gestionComplejos.toString());
	}

// ---------------------Método privado ingresar opcion del Menu Principal--------------------------

	private static MenuPrincipal ingresarOpcionDelMenuPrincipal() {

		int opcion;
		do {

			mostrarPorPantalla(MenuPrincipal.obtenerMenuPrincipal());

			opcion = ingreseEntero("\n" + FormatoColorEmojis.FLECHA + "Ingrese una opcion:");

			if (opcion < 1 || opcion > MenuPrincipal.values().length) {// En este método la condicion dentro del if
																		// empezaba en 0, lo cambié a 1 porque sino la
																		// opcion de salir quedaba fuera de rango.
																		// Cambié ademas el >= por solo > sino siempre
																		// va a dar msj "Opcion Incorrecta. Intentelo
																		// denuevo:" cuando se marque el 5. Lo mismo
																		// para el while.

				mostrarPorPantalla(FormatoColorEmojis.ROJO + FormatoColorEmojis.ADVERTENCIA
						+ "Opcion Incorrecta. Intentelo denuevo:" + FormatoColorEmojis.RESET);
			}

		} while (opcion < 1 || opcion > MenuPrincipal.values().length);

		return MenuPrincipal.values()[opcion - 1];
	}

//---------------------------Método ingresar rol delegacion del enum------------------------------------------

	private static RolDelegacion ingresarRolDelegacion() {

		int opcion;

		do {
			mostrarPorPantalla(RolDelegacion.obtenerMenuRolDelegacion());

			opcion = ingreseEntero("\n" + FormatoColorEmojis.FLECHA + "Ingrese rol:");

			if (opcion < 1 || opcion > RolDelegacion.values().length) {
				mostrarPorPantalla(FormatoColorEmojis.ROJO + FormatoColorEmojis.ADVERTENCIA
						+ "Opcion incorrecta. Intentelo denuevo" + FormatoColorEmojis.RESET);
			}
		} while (opcion < 1 || opcion > RolDelegacion.values().length);

		return RolDelegacion.values()[opcion - 1];
	}

//-----------------Método privado ingresar por teclado mensaje String---------------------- 

	private static String ingreseString(String mensaje) {
		mostrarPorPantalla(mensaje);
		return teclado.nextLine();
	}

//------------------------------Método Ingresar entero por teclado------------------------------

	private static int ingreseEntero(String mensaje) {
		mostrarPorPantalla(mensaje);
		return Integer.parseInt(teclado.nextLine());
	}
//--------------------------------Método mostrar por pantalla------------------------------------

	private static void mostrarPorPantalla(String mensaje) {
		System.out.println(mensaje);
	}

}
