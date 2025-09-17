// El código muestra un hashMap de paises con sus capitales, el cual mediante una entrada Scanner pide el país 
//y con un get al hashmap muestra el Value del key solicitado, en caso que no lo encuentre, muestra "No conozco la respuesta"
// y da espacio a una nueva entrada con un put al hashMap y registra la Key y el value
// si realizar posterior la consulta de este ultimo dato, te lo muestra correctamente

package codigoOtros7;

import java.util.HashMap;// se importa HasMap de java.util
import java.util.Scanner;// se importa Scanner de java.util

public class codigoOtros7 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);

	    HashMap<String, String> capitales = new HashMap<>(); // se renombra el hashmap para que coincida con las entradas y se cambian los timpos de dato de entrada a String

	    capitales.put("Canadá", "Otawwa");
	    capitales.put("Estados Unidos", "Washington DC");
	    capitales.put("México", "CDMX"); // ya no es df, se cambia por CDMX
	    capitales.put("Belice", "Belmopán");
	    capitales.put("Costa rica", "San José");
	    capitales.put("El Salvador", "San Salvador"); // se agrega la capital
	    capitales.put("Guatemala", "Ciudad de Guatemala");
	    capitales.put("Honduras", "Tegucigalpa");
	    capitales.put("Nicaragua", "Managua");
	    capitales.put("Panamá", "Panamá");
	   
	    String c = "";

	    do {
	      System.out.print("Escribe el nombre de un país y te diré su capital: ");// se corrige expresión del sysout
	      c = s.nextLine(); // se corrige a nextLine
	      
	      if (!c.equals("salir")) {// se agrega la s a equals
	        if (capitales.containsKey(c)) { // se modifica ca a capitales, y containsValue por containsKey
	          System.out.print("La capital de " + c);// se corrige expresión del sysout
	          System.out.println(" es " + capitales.get(c));// se cambia put por get para obtener la capital
	        } else {
	          System.out.print("No conozco la respuesta ");
	          System.out.print("¿cuál es la capital de " + c + "?: ");
	          String ca = s.nextLine();
	          capitales.put(c, ca);// se cambia ca por capitales
	          System.out.println("Gracias por enseñarme nuevas capitales");
	        }// else
	      }// if
	    } // do
	    while (!c.equals("salir"));// se corrige palabra de bulce while y agrega parentesis faltante
	  //se ajustan llaves de ciere
	}// main 

}// class
