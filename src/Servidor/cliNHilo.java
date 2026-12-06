package Servidor;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;

public class cliNHilo implements Runnable {
	
	public Socket cliS;
	public BufferedReader entrada;
	public BufferedWriter salida; // creadas como atributos de la clase, para poder utilizarlos en el metdo enviar
	public String nom; //Como esta va a ser nuestra "clase" jugador, debo guardar el nombre de cada jugador
	public salaManejador salaGen;
	public String codSala; //si es null no esta en ninguna sala, si no es la key de la sala
	
	public cliNHilo(Socket a, salaManejador b) {
		this.cliS=a;
		this.nom=null;
		this.salaGen=b;
		this.codSala=null;
	}

	@Override
	public void run() {
		try (BufferedReader entradaC = new BufferedReader(new InputStreamReader(this.cliS.getInputStream()));
				BufferedWriter salidaC = new BufferedWriter(new OutputStreamWriter(this.cliS.getOutputStream()));) {
			this.entrada=entradaC; //creados entradaC y salidaC, para poder usar try with resources
			this.salida=salidaC;
			
			boolean conexAbierta=true;
			
			while (conexAbierta) {
				this.enviar("Introduce el número correspondiente para seleccionar la opción:");
				this.enviar("1. Crear Sala");
				this.enviar("2. Unirse a Sala"); //Cuando una sala tenga 2 jugadores, el juego comenzara de manera automatica
				this.enviar("3. Ver Ranking");
				this.enviar("0. Salir");
				String selec = entrada.readLine();

				switch (selec) {
				
					case "1":
						this.codSala=this.salaGen.crearSala(this); //TODO: mostrar el numero de la sala
						break;
					case "2":
						this.salaGen.unirseSala(this, null);
						break;
					case "3":
						break;
					case "0":
						conexAbierta=false;
						break;
					default:
						this.enviar("El mensaje introducido no se encuentra en el rango aceptable, vuelve a intentarlo");
						break;
				}	
			}
			
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		
	}
	
	public void enviar(String a) { //Creado para ahorrar tiempo y ayudar a la nitidez
		try {
			this.salida.write(a);
			this.salida.newLine();
			this.salida.flush();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
