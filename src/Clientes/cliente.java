package Clientes;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class cliente {
	public static final int puertoS= 5555;
	
	public static void main(String[] args) {
		ExecutorService poolHi = Executors.newCachedThreadPool();
		try (Socket servidorS = new Socket("localhost", puertoS);
				BufferedReader entrada = new BufferedReader(new InputStreamReader(servidorS.getInputStream()));
				BufferedWriter salida = new BufferedWriter(new OutputStreamWriter(servidorS.getOutputStream()));) {
			servLeerHilo lP= new servLeerHilo(entrada);
			poolHi.execute(lP); //Lectura constante establecida
			Scanner tec= new Scanner(System.in);
			String env;
			while(true) {
				env=tec.nextLine();
				salida.write(env);
				salida.newLine();
				salida.flush();
			}
			

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
