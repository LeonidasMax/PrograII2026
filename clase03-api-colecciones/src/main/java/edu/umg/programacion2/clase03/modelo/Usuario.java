package edu.umg.programacion2.clase03.modelo;

import java.util.Comparator; /**Se llama sentencia de importación (o la orden de "traer la herramienta")*/

/**
 * Reutiliza encapsulamiento con getters (ya visto en Prog 1 y en el
 * catálogo de la clase anterior). Es inmutable a propósito: una vez
 * cargado desde el API, un usuario no cambia sus datos.
 */
public class Usuario { //Esto es como decir: "¡Atención! A partir de aquí vamos a inventar el molde oficial para crear a nuestros 
	                   //usuarios". Cada usuario que programemos va a seguir estrictamente estas reglas y se llama "Definición de 
					   //la clase (Class)

	private final String id;
	private final String nombreCompleto;
	private final String pais;
	private final String ciudad;
	private final int edad;
	private final String email;
	private final String phone; /*estos son Atributos o variables de instancia (Fields). Son las características del usuario
	 							  también llamado LOS CAMPOS */

	public Usuario(String id, String nombreCompleto, String pais, String ciudad, int edad, String email, String phone) {
		this.id = id;
		this.nombreCompleto = nombreCompleto;
		this.pais = pais;
		this.ciudad = ciudad;
		this.edad = edad;
		this.email = email; /*Cuando decides crear un nuevo usuario en tu programa, le inyectas estos datos por aquí y la 
							  máquina los acomoda y los sella dentro del objeto usando la palabra this ESTA PARTE SE LLAMA 
							  EL CONSTRUCTOR DE LA CLASE */
	}

	/*Como los datos de los atributos están protegidos con llave (private), estos pequeños métodos actúan como ventanitas con 
	 * cristal blindado. Permiten que otras partes de tu programa lean la información de forma segura, pero sin modificarla. 
	 * SE LLAMAN MÉTODOS DE ACCESO O GETTERS*/
	
	public String getId() {
		return id;
	}

	public String getNombreCompleto() {
		return nombreCompleto;
	}

	public String getPais() {
		return pais;
	}

	public String getCiudad() {
		return ciudad;
	}

	public int getEdad() {
		return edad;
	}

	public String getEmail() {
		return email;
	}

	/*SE LLAMA METODO toString Es el traductor de la tarjeta. Toma todos los datos dispersos del usuario (el ID, el nombre, 
	 * la edad, el correo, etc.) y los junta en una sola oración limpia y ordenada para que se pueda imprimir o leer 
	 * fácilmente en la pantalla de la computadora.*/
	@Override
	public String toString() {
		return String.format("[%s] %s (%d años) - %s, %s - %s", id, nombreCompleto, edad, ciudad, pais, email, phone);
	}

	/**
	 * Comparator reutilizable para ordenar usuarios por edad, de mayor a
	 * menor. Se implementa con una clase anónima (no con lambda) porque en
	 * Prog 2 todavía no cubrimos lambdas: es exactamente la misma idea de
	 * "implementar una interface" que vimos con Vehiculo en la clase 1, solo
	 * que esta vez la interface (Comparator) ya viene del JDK.  LLAMADO COMPARATOR CON CLASE ANÓNIMA; Es el ayudante externo 
	 * para ordenar. Aunque no es una característica propia del usuario, vive aquí guardado para cuando necesites comparar 
	 * a dos usuarios y decidir quién va primero basándose en su edad (ordenándolos de mayor a menor).
	 */
	public static final Comparator<Usuario> POR_EDAD_DESC = new Comparator<Usuario>()  /*Imagina que contratas a un juez experto 
	            en filas y le pones un letrero que dice POR_EDAD_DESC (que significa: "Ordenados por edad, del más grande al más 
	            pequeño"). Este juez nace listo para ayudar a ordenar la lista de usuarios cada vez que se lo pidas. */ 
	
	{
		@Override /*Es como ponerle su gafete o placa oficial al juez. Con esto le avisa a la computadora: "Yo sé exactamente 
		            cuáles son las reglas obligatorias para ordenar, y voy a cumplir con todas".*/
		public int compare(Usuario u1, Usuario u2) { /*Este es el momento exacto en el que el juez agarra a dos usuarios de 
													   la mano (al primero lo llama u1 y al segundo u2) para compararlos y 
													   decidir cuál de los dos debe ir más adelante en la fila.*/
			return Integer.compare(u2.getEdad(), u1.getEdad());
			/*Aquí está el truco de magia del juez. Normalmente los números van del más pequeño al más grande (1, 2, 3...). 
			 * Pero como queremos que el orden sea de mayor a menor (del más grande al más pequeño), el juez hace trampa al 
			 * revés: agarra primero la edad del segundo niño (u2) y la compara con la del primero (u1).  Al hacer esa 
			 * comparación al revés, la computadora entiende mágicamente que el que tenga más años debe ir primero en la fila. 
			 * ¡Y listo! El juez termina su trabajo dejando a todos ordenados por su edad.*/
		}
	};
}
