package ar.edu.unlam.pb1.interfaz.formato;

public class FormatoColorEmojis {

	/*
	 * Codigo de color ANSI: 
	 * 
	 * 1. ¿Qué son? 
	 * 
	 * Los códigos de escape ANSI son secuencias de caracteres invisibles o de control que las consolas de comandos modernas
	 * interpretan como "órdenes de formato" (cambiar color de texto, color de fondo, estilo de fuente, etc.) 
	 * en lugar de imprimirlos directamente en pantalla.
	 * 
	 * 2. ¿Cómo están compuestos?
	 * 
	 *  Comienzan con la secuencia Unicode '\u001B' (que representa el carácter de control "Escape" o ESC),
	 *   seguido de un corchete '[' y el número identificador del color o estilo 
	 *   (por ejemplo,'31' para el rojo o '32' para el verde), cerrando con la letra 'm'. 
	 *   
	 * 3. ¿Por qué es fundamental el RESET? 
	 * 
	 * El código RESET '\u001B[0m' le indica a la terminal que restablezca los valores por defecto. 
	 * Si nos olvidamos de concatenarlo al final de un mensaje, todo el texto que imprima la consola a
	 * partir de ese momento seguirá pintado de ese color de forma indefinida.
	 */

	public static final String RESET = "\u001B[0m";
	public static final String ROJO = "\u001B[31m";
	public static final String VERDE = "\u001B[32m";
	public static final String AMARILLO = "\u001B[33m";
	public static final String AZUL = "\u001B[34m";
	public static final String CELESTE = "\u001B[36m";
	public static final String NEGRITA = "\u001B[1m";

	// Emojis:

	public static final String EXITO = "✅ ";
	public static final String ERROR = "❌ ";
	public static final String MENU = "📌 ";
	public static final String FUTBOL = "⚽ ";
	public static final String HOTEL = "🏨 ";
	public static final String MIEMBRO = "👤 ";
	public static final String SELECCION = "🏳️ ";
	public static final String LISTA = "📝 ";
	public static final String NUMERO = "🔢 ";
	public static final String FLECHA = "👉 ";
	public static final String TROFEO = "🏆 ";
	public static final String ADVERTENCIA = "⚠️ ";
	public static final String ESTADISTICA = "📊 ";
	public static final String FUEGO = "🔥 ";
	public static final String SALUDO = "👋 ";
	
	/*¿Por qué usamos constantes?
	 * 
	 *  1. "public": Permite usar los colores/emojis en cualquier clase (Interfaz, Enums, etc.).
     *	2. "static": No hace falta crear un objeto con 'new' para usarlos (se consumen directo).
     *	3. "final": Son inmutables (nadie los puede cambiar por error durante la ejecución).
     *	4. Centralización: Si queremos cambiar un emoji o color, se modifica acá una sola vez.
     *
	 * */
	
	/*
	 * CHICOS, LES DEJO ESTO POR SI LES DA ERROR CON LOS EMOJIS O SI NO VEN LOS COLORES EN LA CONSOLA:
	 *
	 * 1) ERROR AL GUARDAR (Para que deje usar emojis tipo ✅, ❌, ⚽, etc.)
	 * Si les salta un cartel de "Save Problems" o algo de "Cp1252" cuando quieren guardar,
	 * es porque Eclipse viene configurado por defecto con un formato viejo. Lo arreglan así:
	 * - Vayan arriba a: 
	 * - Window -> Preferences.
	 * - En el buscador de la izquierda escriban "Workspace" y hagan clic ahí.
	 * - Abajo de todo busquen la parte que dice "Text file encoding".
	 * - Marquen la opción "Other" y elijan "UTF-8" de la listita.
	 * - Le dan a "Apply and Close" y listo! Ya los deja guardar.
	 *
	 * 2) PLUGIN PARA QUE SE VEAN LOS COLORES EN ECLIPSE (ANSI)
	 * Si en vez de colores en la consola les aparecen cosas raras como [31m o [36m,
	 * es porque la consola de Eclipse en Windows no los entiende por defecto. Se bajan esto:
	 * - Vayan arriba a: 
	 * - Help -> Eclipse Marketplace...
	 * - En la barra de búsqueda ("Find") escriban "ANSI" y denle Enter.
	 * - Busquen el que dice "ANSI Escape in Console" (o "Ansi Console") y denle a "Install".
	 * - Acepten las condiciones, denle a "Finish" y dejen que se reinicie el Eclipse.
	 * - Si les llega a saltar un cartel sobre el tamaño de la consola, marquen "Never remind me again".
	 *
	 */
}
