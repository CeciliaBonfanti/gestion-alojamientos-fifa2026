package ar.edu.unlam.pb1.interfaz.enums;

import ar.edu.unlam.pb1.interfaz.formato.FormatoColorEmojis;

public enum MenuPrincipal {

	
	REGISTRAR_UN_NUEVO_COMPLEJO_DE_HOSPEDAJE("Registrar un nuevo complejo de hospedaje"),
	HOSPEDAR_UN_MIEMBRO_DE_DELEGACION_EN_UN_COMPLEJO("Hospedar un miembro de delegación en un complejo"),
	CONSULTAR_PORCENTAJE_DE_OCUPACION_DE_UN_COMPLEJO("Consultar porcentaje de ocupación de un complejo"),
	DETERMINAR_EL_COMPLEJO_CON_MAYOR_NIVEL_DE_OCUPACION("Determinar el complejo con mayor nivel de ocupación"),
	MOSTRAR_COMPLEJOS("Mostrar todos los complejos"),
	MOSTRAR_COMPLEJOS_ORDENADOS_POR_CAPACIDAD("Mostrar todos los complejos ordenados de forma descendiente segun su capacidad"),
	SALIR("Salir");
	//Atributo
	private String descripcion;
	
	//Constructor
	private MenuPrincipal(String descripcion) {
		this.descripcion=descripcion;
	}

	//Metodo obtener descripcion
	public String obtenerDescripcion() {
		return descripcion;
	}
	
	
	//Metodo estatico obtener menu principal
	public static String obtenerMenuPrincipal() {
		MenuPrincipal [] opciones = MenuPrincipal.values();
		String menu = "\n"+FormatoColorEmojis.AMARILLO + FormatoColorEmojis.MENU+"-------Menu Principal-------" + FormatoColorEmojis.RESET + "\n";
		for (int i = 0; i < opciones.length; i++) {
			menu += "\n" + FormatoColorEmojis.CELESTE + (i+1) + "." + FormatoColorEmojis.RESET + opciones[i].obtenerDescripcion();
		}
		return menu;
	}
}
