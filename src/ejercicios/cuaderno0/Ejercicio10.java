package ejercicios.cuaderno0;

import java.io.File;
import java.io.IOException;

public class Ejercicio10 {

	public static void main(String[] args) throws InterruptedException, IOException {
		System.out.println("--- Sin directory()");
		Lanzador.para("ejercicios.cuaderno0.DondeEstoy").inheritIO().start().waitFor();
		
		System.out.println("--- Con directory(new File(\"datos\"))");
		ProcessBuilder pb = Lanzador.para("ejercicios.cuaderno0.DondeEstoy");
		pb.directory(new File("datos"));
		pb.inheritIO().start().waitFor();
	}
}
