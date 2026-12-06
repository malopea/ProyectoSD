package Servidor;

import java.nio.charset.Charset;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

public class salaManejador {
	
	public ConcurrentHashMap<String, sala> listaSalas=new ConcurrentHashMap<>(); //concurrent es como un hashmap normal, pero que permite su uso en servidores concurrentes
	
	public salaManejador() {
		
	}
	
	public void crearSala(cliNHilo a) {
		//Como quieor que tambien haya letras, random por si solo no sirve
		String posibCar = "qwertyuiopasdfghjklzxcvbnm1234567890"; //hay 36 caracteres porque he quitado la ñ
		int i =5;
		char[] cod= new char[5];
		Random aleat = new Random();
		int ind=0;
		while (i!=0) {
			ind = aleat.nextInt(0, 36);
			cod[i]=posibCar.charAt(ind);
			i--;
		} //Creada el codigo de la sala
		
		
		String codStr = new String(cod);
		sala salaAct= new sala(codStr,a);
		listaSalas.put(codStr, salaAct);	
		
		//necesidad de devolver algo para saber la sala creada (me debato entre string y el objeto sala)
	}
	
	public boolean unirseSala(cliNHilo a, String codP) {
		sala pos=this.listaSalas.get(codP);
		if(pos==null) {
			//sala inexistente, comando mal puesto
			return false;
		}
		else {
			boolean result=pos.anadirP2(a); //true si consigue meterla, false caso contrario
			return result;
		}
	}
	
	public void eliminarSala(String cod) {
		this.listaSalas.remove(cod);	
	}
	

}
