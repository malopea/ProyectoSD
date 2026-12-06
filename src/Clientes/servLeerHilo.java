package Clientes;

import java.io.BufferedReader;
import java.io.IOException;

public class servLeerHilo implements Runnable{
	
	public BufferedReader entrada;
	
	public servLeerHilo (BufferedReader a) {
		this.entrada=a;
	}

	@Override
	public void run() {
		String mostrar;
		try {
			mostrar=this.entrada.readLine();
			while(mostrar!=null) {
				System.out.println(mostrar);
				mostrar=this.entrada.readLine();
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.exit(0);
		
	}
}
