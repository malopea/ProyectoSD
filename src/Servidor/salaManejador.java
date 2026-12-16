package Servidor;

import java.nio.charset.Charset;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

public class salaManejador {
	
	public ConcurrentHashMap<String, sala> listaSalas=new ConcurrentHashMap<>(); //concurrent es como un hashmap normal, pero que permite su uso en servidores concurrentes
	public gestorXML gestPregs;
	
	public salaManejador(gestorXML a) {
		this.gestPregs=a;
		
	}
	
	public String crearSala(cliNHilo a) {
		//Como quieor que tambien haya letras, random por si solo no sirve
		String posibCar = "qwertyuiopasdfghjklzxcvbnm1234567890"; //hay 36 caracteres porque he quitado la ñ
		int i =0;
		char[] cod= new char[5];
		Random aleat = new Random();
		int ind=0;
		while (i<5) {
			ind = aleat.nextInt(0, 36);
			cod[i]=posibCar.charAt(ind);
			i++;
		} //Creada el codigo de la sala
		
		
		String codStr = new String(cod);
		sala salaAct= new sala(codStr,a,this.gestPregs.getPregsPart());
		listaSalas.put(codStr, salaAct);	
		
		return codStr;
	}
	
	public String unirseSala(cliNHilo a, String codP) {
		sala pos=this.listaSalas.get(codP.trim().toLowerCase());
		if(pos==null) {
			//sala inexistente, comando mal puesto
			return null;
		}
		else {
			boolean result=pos.anadirP2(a); //true si consigue meterle, false caso contrario
			if(result) {
				return codP.trim().toLowerCase();
			}
			else {
				return null;
			}
		}
	}
	
	public void eliminarSala(String cod) {
		this.listaSalas.remove(cod);	
	}
	
	public sala buscarSala(String cod) {
		if(cod==null) {
			return null;
		}
		return this.listaSalas.get(cod);
	}
	
	
	

}
