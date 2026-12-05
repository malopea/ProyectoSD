package Servidor;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;

public class cliNHilo implements Runnable {
	
	public Socket cliS;
	
	public cliNHilo(Socket a) {
		this.cliS=a;
	}

	@Override
	public void run() {
		try (BufferedReader entrada = new BufferedReader(new InputStreamReader(this.cliS.getInputStream()));
				BufferedWriter salida = new BufferedWriter(new OutputStreamWriter(this.cliS.getOutputStream()));) {
			salida.write("Conectado Correctamente");
			salida.newLine();
			salida.flush();
			String mPrueba=entrada.readLine();
			System.out.println(mPrueba);
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
