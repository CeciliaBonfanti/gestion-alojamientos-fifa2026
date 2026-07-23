package ar.edu.unlam.pb1.dominio;

import ar.edu.unlam.pb1.dominio.enums.RolDelegacion;

import ar.edu.unlam.pb1.interfaz.formato.FormatoColorEmojis;

public class MiembroDelegacion {
		private int credencialId;
		private String nombre;
		private RolDelegacion rol;

		public MiembroDelegacion(int credencialId, String nombre, RolDelegacion rol) {

			this.credencialId = credencialId;
			this.nombre = nombre;
			this.rol = rol;
		}

		public int getCredencialId() {
			return credencialId;
		}

		public String getNombre() {
			return nombre;
		}

		public RolDelegacion getRol() {
			return rol;
		}
		
		public String toString() {
		    return FormatoColorEmojis.CELESTE + FormatoColorEmojis.NUMERO + "Credencial: " + FormatoColorEmojis.RESET + credencialId
		         + "\n" + FormatoColorEmojis.CELESTE + FormatoColorEmojis.MIEMBRO + "Nombre: " + FormatoColorEmojis.RESET + nombre
		         + "\n" + FormatoColorEmojis.CELESTE + FormatoColorEmojis.LISTA + "Rol: " + FormatoColorEmojis.RESET + rol;
		}
}
