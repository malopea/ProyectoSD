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
	
	public cliNHilo(Socket a) {
		this.cliS=a;
	}

	@Override
	public void run() {
		try (BufferedReader entradaC = new BufferedReader(new InputStreamReader(this.cliS.getInputStream()));
				BufferedWriter salidaC = new BufferedWriter(new OutputStreamWriter(this.cliS.getOutputStream()));) {
			this.entrada=entradaC; //creados entradaC y salidaC, para poder usar try with resources
			this.salida=salidaC;
			
			//			salida.write("Conectado Correctamente");
//			salida.newLine();
//			salida.flush();
//			String mPrueba=entrada.readLine();
//			System.out.println(mPrueba);
			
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
