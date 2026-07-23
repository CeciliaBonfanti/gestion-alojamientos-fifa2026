package ar.edu.unlam.pb1.dominio.enums;

import ar.edu.unlam.pb1.interfaz.formato.FormatoColorEmojis;

public enum RolDelegacion {
		JUGADOR("Jugador"),
		CUERPO_TECNICO("Cuerpo Tecnico"),
		MEDICO_Y_KINESIOLOGO("Médico y Kinesiologo"),
		DIRIGENTE("Dirigente");
	
	private String descripcion;
	
	private RolDelegacion(String descripcion) {
		this.descripcion=descripcion;
	}

	public String obtenerDescripcion() {
		return descripcion;
	}
	
	public static String obtenerMenuRolDelegacion() {
		
		RolDelegacion [] opciones = RolDelegacion.values();
		
		String menu = "\n" + FormatoColorEmojis.AMARILLO + FormatoColorEmojis.MENU + "-------Menu Rol Delegacion-------" + FormatoColorEmojis.RESET + "\n";
		
		for (int i = 0; i < opciones.length; i++) {
			menu+="\n" + FormatoColorEmojis.CELESTE + (i+1) + "." + FormatoColorEmojis.RESET + opciones[i].obtenerDescripcion();
		}
		return menu;
	}
}
