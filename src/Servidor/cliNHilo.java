package Servidor;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.concurrent.BrokenBarrierException;

public class cliNHilo implements Runnable {
	
	public Socket cliS;
	public BufferedReader entrada;
	public BufferedWriter salida; // creadas como atributos de la clase, para poder utilizarlos en el metdo enviar
	public String nom; //Como esta va a ser nuestra "clase" jugador, debo guardar el nombre de cada jugador
	public salaManejador salaGen;
	public String codSala; //si es null no esta en ninguna sala, si no es la key de la sala
	
	public cliNHilo(Socket a, salaManejador b) {
		this.cliS=a;
		this.nom=null;
		this.salaGen=b;
		this.codSala=null;
	}

	@Override
	public void run() {
		try (BufferedReader entradaC = new BufferedReader(new InputStreamReader(this.cliS.getInputStream()));
				BufferedWriter salidaC = new BufferedWriter(new OutputStreamWriter(this.cliS.getOutputStream()));) {
			this.entrada=entradaC; //creados entradaC y salidaC, para poder usar try with resources
			this.salida=salidaC;
			
			boolean conexAbierta=true;
			
			this.enviar("Introduce tu nombre");
			this.nom = entrada.readLine();
			
			while (conexAbierta) {
				if(this.codSala==null) { //Menu cuando no esta en sala
					this.enviar("Introduce el número correspondiente para seleccionar la opción:");
					this.enviar("1. Crear Sala");
					this.enviar("2. Unirse a Sala"); 
					this.enviar("3. Ver Ranking");
					this.enviar("0. Salir");
					String selec = entrada.readLine();
					if (selec == null) {
						selec = "0";
					}
					switch (selec) {
					
						case "1":
							if(this.codSala!=null) {
								this.enviar("Ya estas en una sala, salte de ella antes de crear una nueva.");
							}
							else {
								this.codSala=this.salaGen.crearSala(this); 
								this.enviar("El codigo de la sala es:");
								this.enviar(this.codSala); 
							}
							break;
						case "2":
							this.enviar("Introduce el codigo de 5 caracteres para entrar a la sala (no es sensible a mayusculas)");
							String codC2 = entrada.readLine();
							this.codSala=this.salaGen.unirseSala(this, codC2);
							if(codSala==null) {
								this.enviar("No existen salas con ese codigo");
							}
							else {
								this.enviar("Te has unido a la sala con el codigo:");
								this.enviar(this.codSala);
							}
							break;
						case "3": 
							ArrayList<String> most=this.salaGen.gestPregs.obtRank();
							int i=0;
							while(i<most.size()) {
								this.enviar(most.get(i));
								i++;
							}
							break;
						case "0":
							conexAbierta=false;
							break;
						case null:
							
						default:
							this.enviar("El mensaje introducido no se encuentra en el rango aceptable, vuelve a intentarlo");
							break;
					}
				}
				else { //Menu cuando esta en una sala
					this.enviar("Introduce el número correspondiente para seleccionar la opción:");
					this.enviar("1. Empezar partida (Marcar como listo)"); //Si todavia no tiene compañero, le saldra un mensaje, se empezara en cuanto tengas compañero
					this.enviar("2. Ver compañero"); //Si uno de los 2 no esta "listo" podran comprobar el nombre del otro compañero
					this.enviar("3. Salir/Cerrar la sala"); //si es el creador de la sala se cerrara, si no, se saldra y la dejara medio vacia
					this.enviar("0. Salir"); //Aplicara la opcion 3 y luego cerrara el cliente
					String selec = entrada.readLine();
					if (selec == null) {
						selec = "0";
					}
					switch (selec) {
					
						case "1": 
							sala salaAct= this.salaGen.buscarSala(this.codSala);
							if(salaAct!=null) {
								if(salaAct.getP2()==null) {
									this.enviar("Todavia no hay un compañero en esta sala");
								}
								else {
									if(this==salaAct.getP1()) {
										salaAct.listoP1=true;
									}
									else {
										salaAct.listoP2=true;
									}
									if(!salaAct.partidaLista()) {
										this.enviar("Esperando a que tu compañero este listo...");
										while(!salaAct.partidaLista()&&salaAct.getP2()!=null &&this.codSala!=null) {
											Thread.sleep(200); //Si no gasta demasiados recursos
										}
									}
									//Comenzar partida
									this.jugarPartida(salaAct);
									
								}
								
								
							}
							else { //Se ha borrado la sala 
								this.codSala = null;
							}
							break;
						case "2":
							String nComp;
							sala actual; 
							actual=this.salaGen.buscarSala(this.codSala);
							if (actual == null) {
								this.enviar("El administrador ha eliminado la sala");
								this.codSala = null; 
								
							}
							else {
								if(actual.getP2()==null) {
									this.enviar("Todavia no hay un compañero en esta sala");
								}
								else {
									if(actual.getP2()==this) {
										this.enviar(actual.getP1().getNombre());
									}
									else {
										this.enviar(actual.getP2().getNombre());
									}
									
								}
							}
							
							
							break;
						case "3":  //Si es el P2 la sala no se elimina, simplemente se deja un espacio vacio
							sala actual3;
							actual3 = this.salaGen.buscarSala(this.codSala);
							if(actual3!=null) {
								if(actual3.getP2()!=null) { //existe P2
									if(actual3.getP2()==this) { //es p2
										actual3.borrarP2();
																				
									}
									else { //es p1,
										cliNHilo p2= actual3.getP2();
										p2.codSala=null;
										actual3.borrarP2();
										this.salaGen.eliminarSala(this.codSala);
										p2.enviar("El administrador de la sala ha eliminado la sala");
									}
								}
								else { //no existe P2, osea es P1 solo y eres tu
									this.salaGen.eliminarSala(this.codSala);
								}
								this.codSala=null;
							}	 
							break;
						case "0":  
							sala actual0;
							actual0 = this.salaGen.buscarSala(this.codSala);
							if(actual0!=null) {
								if(actual0.getP2()!=null) { //existe P2
									if(actual0.getP2()==this) { //es p2
										actual0.borrarP2();
																				
									}
									else { //es p1,
										cliNHilo p2= actual0.getP2();
										p2.codSala=null;
										actual0.borrarP2();
										this.salaGen.eliminarSala(this.codSala);
										p2.enviar("El administrador de la sala ha eliminado la sala");
									}
								}
								else { //no existe P2, osea es P1 solo y eres tu
									this.salaGen.eliminarSala(this.codSala);
								}
								this.codSala=null;
							}
							conexAbierta=false;
							break;
						default:
							this.enviar("El mensaje introducido no se encuentra en el rango aceptable, vuelve a intentarlo");
							break;
					}
				}
					
			}
			
		} catch (IOException | InterruptedException e) {
			
			e.printStackTrace();
		}
		
	}
	
	public void enviar(String a) { //Creado para ahorrar tiempo y ayudar a la nitidez
		try {
			this.salida.write(a);
			this.salida.newLine();
			this.salida.flush();
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
	public String getNombre() {
		return this.nom;
	}
	
	public void jugarPartida(sala sala) {
		this.enviar("Comenzando Partida");
		this.enviar("Tendreís 30 segundos para responder cada pregunta con una opción");
		this.enviar("Para responder escribir el número que precede la respuesta");
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		int i=0;
		while(i<5) {
			this.ejecutarRonda(sala,i+1);
			i++;
		}
		if(sala.puntuacion==100) {
			this.enviar("¡¡¡Habeis respondido todas las perguntas iguales!!!");
			this.enviar("Iniciando ronda extra");
			this.ejecutarRonda(sala,6);
		}
		boolean esP1;
		esP1=(sala.getP1()==this);
		if(esP1) {
			int ptosExt=this.anadirPtosNombre(this.nom, sala.getP2().nom);
			sala.puntuacion=sala.puntuacion+ptosExt;
			if(sala.puntuacion<0) {
				sala.puntuacion=0;
			}
			if(sala.puntuacion>100) {
				if(sala.puntuacion>1000) {
					sala.puntuacion=1000;
				}
				else {
					sala.puntuacion=100;
				}
			}
		}
		
		
		
		try {
			sala.barrera.await();
			this.enviar("Vuestra puntuación es " + sala.puntuacion + "!!!!");
			sala.barrera.await();
		} catch (InterruptedException | BrokenBarrierException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		esP1=(sala.getP1()==this);
		if(esP1) {
			this.salaGen.gestPregs.guardarPareja(nom, sala.getP2().nom, sala.puntuacion);
			this.salaGen.eliminarSala(this.codSala);
		}
		this.codSala=null;
	}
	
	
	
	public void ejecutarRonda(sala sala,int nRonda) {
		pregunta preg=sala.pregs.get(nRonda-1);
		try {
			boolean quedaT=true;
			sala.barrera.await();
			long tempLim=System.currentTimeMillis()+30000;
			this.enviar("Ronda "+nRonda);
			this.enviar(preg.enunciado);
			int resp=0;
			try {
				this.cliS.setSoTimeout(30000);
				int respP=preg.dif.getNumOpciones();
				int i=0;
				while(i<respP) {
					this.enviar((i+1)+". "+preg.opc.get(i));
					i++;
				}
				while((resp<1||resp>respP)&&quedaT) {
					if(tempLim-System.currentTimeMillis()<=0) {
						quedaT=false;
						resp=0;
					}
					else {
						this.cliS.setSoTimeout((int) (tempLim-System.currentTimeMillis()));
						try {
							resp= Integer.parseInt(this.entrada.readLine().trim());
							if (resp < 1 || resp > respP) {
								this.enviar("Opción invalida, introduce un numero adecuado");
							}
						} catch (NumberFormatException e) {
							this.enviar("Eso no es un número, introduce un numero adecuado");
							resp = 0;
						}
						
					}
					
				}
			}
			catch(SocketTimeoutException e) {
				this.enviar("Tiempo sobrepasado");
				resp=0;
				
			}
			finally {
				this.cliS.setSoTimeout(0);
			}
			sala.guardarResp(this, resp);
			this.enviar("Esperando a que tu amigo responda");
			sala.barrera.await();
			boolean esP1;
			esP1=(sala.getP1()==this);
			if(esP1) {
				if(sala.respIguales()) {
					sala.puntuacion=sala.puntuacion+preg.dif.getPuntos();
				}
				sala.respP1=0;
				sala.respP2=0;
			}
			sala.barrera.await();
			Thread.sleep(2000);//Para que no vayan tan rapido
		
			
			
			
			
		} catch (InterruptedException | BrokenBarrierException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SocketException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public int anadirPtosNombre(String n1, String n2) {
		int i=0;
		int i2;
		n1=n1.trim().toLowerCase();
		n2=n2.trim().toLowerCase();
		int ptosExt=0;
		while(i<n1.length()) {
			i2=0;
			while(i2<n2.length()) {
				if(n1.charAt(i)==n2.charAt(i2)) {
					ptosExt++;
				}
				i2++;
			}
			i++;
		}
		
		return ptosExt;
	}
	

}
