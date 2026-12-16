package ejercicios;

import java.io.IOException;

public class Basico1 {

	public static void main(String[]args) throws IOException, InterruptedException {
		
		ProcessBuilder pb = new ProcessBuilder(args);
		pb.inheritIO();
		
		Process p = pb.start();
		int codigo = p.waitFor();
		
		System.out.println("PID: " + p.pid() + " código " + codigo);
	}
}
