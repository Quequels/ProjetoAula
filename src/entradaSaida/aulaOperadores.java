package entradaSaida;

import java.util.Scanner;

public class aulaOperadores {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
			//variaveis 
			
			float grausCelsius, grausFahnheit ;
			Scanner leia = new Scanner(System.in);
			
			//entrada de dados
			 System.out.println("Insira a tempatura em Celsius: ");
			 grausCelsius = leia.nextFloat();
			 
			 //processamento
			 grausFahnheit = grausCelsius *1.8f +32;
			 
			
			//saida
			 System.out.println(grausCelsius + "°C em Fahnheit é " + grausFahnheit + "°F");
			
		
	}

}
