package Servidor;

import java.net.Socket;

public class cliNHilo implements Runnable {
	
	public Socket cliS;
	
	public cliNHilo(Socket a) {
		this.cliS=a;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		
	}

}
