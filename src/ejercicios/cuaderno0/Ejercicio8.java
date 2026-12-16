package ejercicios.cuaderno0;

import java.io.IOException;

public class Ejercicio8 {

	public static void main(String[] args) throws InterruptedException, IOException {
		System.out.println("--- Versión A: un argumento por elemento");
		ProcessBuilder a = Lanzador.para("ejercicios.cuaderno0.MuestraArgs",
				"Hola mundo", "adiós");
		a.inheritIO().start().waitFor();
		
		System.out.println("--- Versión B: cada palabra por separado");
		ProcessBuilder b = Lanzador.para("ejercicios.cuaderno0.MuestraArgs", 
				"Hola", "mundo", "adiós");
		b.inheritIO().start().waitFor();
	}
}
