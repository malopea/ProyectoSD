package Servidor;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class servidor {
	public static final int puerto= 4321; 
	
	public static void main(String[] args) {
		ExecutorService poolHi = Executors.newCachedThreadPool();
		
		try(ServerSocket servS= new ServerSocket(puerto);) {
			while(true) {
				Socket cliS = servS.accept();
				cliNHilo hilC= new cliNHilo(cliS);
				poolHi.execute(hilC);
			}
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
