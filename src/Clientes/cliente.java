package Clientes;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.Scanner;

public class cliente {
	public static final int puertoS= 5555;
	
	public static void main(String[] args) {
		try (Socket servidorS = new Socket("localhost", puertoS);
				BufferedReader entrada = new BufferedReader(new InputStreamReader(servidorS.getInputStream()));
				BufferedWriter salida = new BufferedWriter(new OutputStreamWriter(servidorS.getOutputStream()));) {
			Scanner tec = new Scanner(System.in);
//			String mPrueb= tec.nextLine();
//			salida.write(mPrueb);
//			salida.newLine();
//			salida.flush();
//			mPrueb =entrada.readLine();
//			System.out.println(mPrueb);

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
