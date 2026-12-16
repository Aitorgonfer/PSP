package examen1ev;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import ejercicios.cuaderno0.Lanzador;

public class Emisor {

    static final Path FICHERO_MENSAJES = Path.of("mensajes.txt");

    static final List<String> MENSAJES_EJEMPLO = List.of(
            "Mañana a las 9 salimos hacia León.",
            "¿Quién trajo el café? ¡Qué rico!",
            "Zorro, yate y xilófono: XYZ.",
            "",
            "El código secreto es PSP-2026.");

    public static void main(String[] args) throws IOException, InterruptedException {
        crearFicheroMensajes();

        // A partir de aquí, tu código
        
        String lectura = Files.readString(Path.of("mensajes.txt"));
        
        Process hijo = Lanzador.para("examen1ev.cesarConsola").start(); 
		
		try (PrintWriter aHijo = new PrintWriter(hijo.outputWriter(), true); 
				BufferedReader deHijo = hijo.inputReader()) { 
			for (String msg : new String[] {"uno", "dos", "FIN"}) { 
				aHijo.println(msg);                  
				String respuesta = deHijo.readLine();  
				System.out.println(msg + " -> " + respuesta); 
			} 
		} 
		System.out.println("Código: " + hijo.waitFor()); 
    }

    /**
     * El programa se ejecuta en ~/PSP-Practicas de la máquina virtual, que se borra
     * en cada ejecución: allí no están los ficheros de tu proyecto. Por eso lo
     * primero es crear mensajes.txt. Si ya existe, no se toca.
     */
    static void crearFicheroMensajes() throws IOException {
        if (Files.notExists(FICHERO_MENSAJES)) {
            Files.write(FICHERO_MENSAJES, MENSAJES_EJEMPLO, StandardCharsets.UTF_8);
        }
    }
}
