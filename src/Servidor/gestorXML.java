package Servidor;

import java.io.File;
import java.util.ArrayList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

public class gestorXML {
	ArrayList<pregunta> listaPregs;
	
	public gestorXML(String rutaXML) {
		this.listaPregs=new ArrayList<>();
		File archXML= new File(rutaXML);
		this.cargaPregs(archXML);
		
	}
	
	public void cargaPregs(File archXML) {
		DocumentBuilderFactory fabr= DocumentBuilderFactory.newInstance();
		try {
			DocumentBuilder bd=fabr.newDocumentBuilder();
			
			
			
		} catch (ParserConfigurationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
