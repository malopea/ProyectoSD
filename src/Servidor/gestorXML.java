package Servidor;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

public class gestorXML {
	ArrayList<pregunta> listaPregs;
	File archXMLRank;
	
	public gestorXML(String rutaXML, String rutaXML2) {
		this.listaPregs=new ArrayList<>();
		File archXML= new File(rutaXML);
		this.archXMLRank=new File(rutaXML2);
		this.cargaPregs(archXML);
		
	}
	
	public void cargaPregs(File archXML) {
		DocumentBuilderFactory fabr= DocumentBuilderFactory.newInstance();
		try {
			DocumentBuilder bd=fabr.newDocumentBuilder();
			Document docPreg= bd.parse(archXML);
			docPreg.getDocumentElement().normalize();
			
			int i=0;
			while(i<docPreg.getElementsByTagName("pregunta").getLength()) {
				Element elemPregunta = (Element) docPreg.getElementsByTagName("pregunta").item(i);
				pregunta p = this.extrPregunta(elemPregunta);
				if (p != null) {
					this.listaPregs.add(p);
				}
				i++;
			
			}
		} catch (ParserConfigurationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SAXException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public pregunta extrPregunta(Element elemPreg) {
		String textoDif = elemPreg.getAttribute("dificultad").toUpperCase();
		dificultad dif = dificultad.valueOf(textoDif);
		String enunciado = elemPreg.getElementsByTagName("enunciado").item(0).getTextContent();
		int i=0;
		ArrayList<String> opc= new ArrayList<>();
		while(i<elemPreg.getElementsByTagName("opcion").getLength()) {
			opc.add(elemPreg.getElementsByTagName("opcion").item(i).getTextContent());
			i++;
		}
		if(opc.size()==dif.getNumOpciones()) {
			pregunta pregAct=new pregunta(dif,enunciado,opc);
			return pregAct;
		}
		else {
			return null;
			
		}
	}
	
	public ArrayList<pregunta> getListaPregs(){
		return this.listaPregs;
	}
	
	public ArrayList<pregunta> getPregsPart(){//2 faciles, 2 intermedias, 1 dificil y 1 extra
		ArrayList<pregunta> pregPart= new ArrayList<>();
		int i=0;
		Random rand= new Random();
		
		int ind=rand.nextInt(this.listaPregs.size());
		while(i<2) {
			if(!pregPart.contains(this.listaPregs.get(ind))) {
				if(this.listaPregs.get(ind).dif==dificultad.FACIL) {
					pregPart.add(this.listaPregs.get(ind));
					i++;
				}
			}
		ind=rand.nextInt(this.listaPregs.size());
		}
		i=0;
		while(i<2) {
			if(!pregPart.contains(this.listaPregs.get(ind))) {
				if(this.listaPregs.get(ind).dif==dificultad.INTERMEDIA) {
					pregPart.add(this.listaPregs.get(ind));
					i++;
				}
			}
		ind=rand.nextInt(this.listaPregs.size());
		}
		i=0;
		while(i<1) {
			if(!pregPart.contains(this.listaPregs.get(ind))) {
				if(this.listaPregs.get(ind).dif==dificultad.DIFICIL) {
					pregPart.add(this.listaPregs.get(ind));
					i++;
				}
			}
		ind=rand.nextInt(this.listaPregs.size());
		}
		i=0;
		while(i<1) {
			if(!pregPart.contains(this.listaPregs.get(ind))) {
				if(this.listaPregs.get(ind).dif==dificultad.EXTRA) {
					pregPart.add(this.listaPregs.get(ind));
					i++;
				}
			}
		ind=rand.nextInt(this.listaPregs.size());
		}
		
		
		return pregPart; 
		
	}
	
	public synchronized void guardarPareja(String nomP1, String nomP2, int ptos) {
		DocumentBuilderFactory fabr = DocumentBuilderFactory.newInstance();
		try {
			DocumentBuilder bd = fabr.newDocumentBuilder();
			Document doc = bd.parse(this.archXMLRank);
			doc.getDocumentElement().normalize();
			Element inic = doc.getDocumentElement();
			Element elPareja = doc.createElement("pareja");
			Element elP1=doc.createElement("jugador1");
			elP1.setTextContent(nomP1);
			elPareja.appendChild(elP1);
			Element elP2=doc.createElement("jugador2");
			elP2.setTextContent(nomP2);
			elPareja.appendChild(elP2);
			Element elPtos=doc.createElement("puntuacion");
			elPtos.setTextContent(String.valueOf(ptos));
			elPareja.appendChild(elPtos);
			Element elRelacion =doc.createElement("estado");
			String rel = rangoAfinidad.obtenerRango(ptos).getNombre();
			elRelacion.setTextContent(rel);
			elPareja.appendChild(elRelacion);
			inic.appendChild(elPareja);
			
			TransformerFactory tf = TransformerFactory.newInstance();
			Transformer transformer = tf.newTransformer();
			transformer.setOutputProperty(OutputKeys.INDENT, "yes");
			transformer.setOutputProperty(OutputKeys.DOCTYPE_SYSTEM, "ranking.dtd");
			transformer.transform(new DOMSource(doc), new StreamResult(this.archXMLRank));
			
			
			
			
		} catch (ParserConfigurationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SAXException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (TransformerException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public synchronized ArrayList<String> obtRank(){ //Obviamente dev arraylistn porque el gestor no puede mostrarlo
		ArrayList<String> fin= new ArrayList<>();
		DocumentBuilderFactory fabr = DocumentBuilderFactory.newInstance();
		try {
			DocumentBuilder bd =fabr.newDocumentBuilder();
			Document doc=bd.parse(this.archXMLRank);
			doc.getDocumentElement().normalize();
			int numParj = doc.getElementsByTagName("pareja").getLength();
			if(numParj==0) {
				fin.add("De momento no existen parejas");
				
			}
			else {
				ArrayList<String> txtParj=new ArrayList<>();
				ArrayList<Integer> ptosParj=new ArrayList<>();
				int i=0;
				while(i<numParj) {
					Element p = (Element) doc.getElementsByTagName("pareja").item(i);
					String j1 = p.getElementsByTagName("jugador1").item(0).getTextContent();
					String j2 = p.getElementsByTagName("jugador2").item(0).getTextContent();
					int ptos = Integer.parseInt(p.getElementsByTagName("puntuacion").item(0).getTextContent());
					String r = p.getElementsByTagName("estado").item(0).getTextContent();
					txtParj.add(j1 + " y " + j2 + " son " + r + " con " + ptos + " puntos.");
					ptosParj.add(ptos);
					i++;
				} //Personas y puntuacion puestos en dos arrays donde la puntuacion de un indice hace referencia a la apreja del mismo indice del otro array
				fin.add("Lista de parejas:");
				int pos=1;
				int iter;
				int cmp;
				while(!ptosParj.isEmpty()) { //Algoritmo poco eficiente, pero util debido a las pocas cantidades de datos utilizados
					iter=0;
					cmp=0;
					while(iter<ptosParj.size()) {
						if(ptosParj.get(iter)>ptosParj.get(cmp)) {
							cmp=iter;							
						}
						iter++;
					}
					fin.add(pos+"º. "+txtParj.get(cmp));
					txtParj.remove(cmp);
					ptosParj.remove(cmp);
					pos++;
				}
				
						
			}
			
			
			
			
		} catch (ParserConfigurationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SAXException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return fin;
	}

}

