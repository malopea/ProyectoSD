package Servidor;

import java.util.ArrayList;
import java.util.concurrent.CyclicBarrier;

public class sala {
	public String cod; //codigo de referencia a la sala, que permite unirse a otro jugador(sera random )
	public cliNHilo P1;//El jugador sera el hilo, al final es el jugador dentro del paquete servidor
	public cliNHilo P2;//Una sala como maximo esta formada por 2 jugadores
	public boolean listoP1;
	public boolean  listoP2;
	public int puntuacion;
	public ArrayList<pregunta> pregs;
	public int respP1;
	public int respP2;
	public CyclicBarrier barrera;
	
	public sala(String a, cliNHilo b, ArrayList<pregunta> c) {
		this.cod=a;
		this.P1=b;
		this.P2=null; //Como es un jugador el que crea la sala, al crearse solo hay 1
		//asignandole null permite saber cuando esta llena o vaciaa
		this.listoP1=false;
		this.listoP2=false;
		this.puntuacion=0;
		this.pregs=c;
		this.respP1=0;
		this.respP2=0;
		this.barrera=new CyclicBarrier(2);
	}
	
	public synchronized boolean anadirP2(cliNHilo a) {
		if(this.estaLlena()) {
			return false;
		}
		this.P2=a;
		return true;
	}
	
	public synchronized boolean estaLlena() {
		return !(this.P2==null);//si p2 null, devuelve false (vacia), au que ahora que lo pienso revisar, si el P1 se va cerrar sala???, o dejar que se meta otro?
	}
	
	public cliNHilo getP1() {
		return this.P1;
	}
	public synchronized cliNHilo getP2() {
		return this.P2;
	}
	
	public String getCod() { //como sera random no se necesita un set
		return this.cod;
	}
	
	public boolean codCorrecto(String a) {
		return this.cod.equalsIgnoreCase(a); //!case sensible
	}
	
	public synchronized void borrarP2() {
		this.P2=null;
	}
	
	public synchronized boolean partidaLista() {
		return this.listoP1&&this.listoP2;
	}
	
	public synchronized boolean repuestasEnv() {
		return (this.respP1!=0)&&(this.respP2!=0); //0 sirve para decir que no ha envieado respuesta, si el tiempo ha acabado y no ha enviado respuesta, tiene 0 y por tanto fallan los 2
	}
	
	public synchronized void resetResp() {
		this.respP1=0;
		this.respP2=0;
	}
	
	public synchronized void guardarResp(cliNHilo jug, int r) {
		if(jug==this.P1) {
			this.respP1=r;
		}
		else {
			this.respP2=r;
		}
	}
	
	public synchronized boolean respIguales() {
		if(this.repuestasEnv()) {
			return this.respP1==this.respP2;
		}
		return false;
	}

}
