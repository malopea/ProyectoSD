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

public class gestorXML {
	ArrayList<pregunta> listaPregs;
	
	public gestorXML(String rutaXML, String rutaXML2) {
		this.listaPregs=new ArrayList<>();
		File archXML= new File(rutaXML);
		File archXMLRank=new File(rutaXML2);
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

}

