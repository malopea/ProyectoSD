package Servidor;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class servidor {
	public static final int puerto= 5555; 
	
	public static void main(String[] args) {
		ExecutorService poolHi = Executors.newCachedThreadPool();
		gestorXML gestXML= new gestorXML("preguntas.xml","ranking.xml");
		salaManejador salaGen= new salaManejador(gestXML);
		
		
		try(ServerSocket servS= new ServerSocket(puerto);) {
			while(true) {
				Socket cliS = servS.accept();
				cliNHilo hilC= new cliNHilo(cliS, salaGen);
				poolHi.execute(hilC);
				
			}
			
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		finally {
			poolHi.close();
		}
		
		
	}

}
