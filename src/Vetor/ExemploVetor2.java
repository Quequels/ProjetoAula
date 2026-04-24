package Vetor;

import java.util.Scanner;

public class ExemploVetor2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner leia = new Scanner(System.in);
		int vetorNumeros[] = new int [3];
		
		
		//popular adicionar itens ao vetor
		for (int indice = 0; indice < 3 ; indice++) {
	 	System.out.println("Digite um número");
	 	vetorNumeros[indice] = leia.nextInt();
	 	
	 	
	  }
		//mostrar os itens do vetor, por isso dois FOR
		for (int indice = 0; indice < 3 ; indice++) {
		 	
		 	System.out.println((indice+1)+ "º elemento: " + vetorNumeros[indice]);
		  }
		//.length fala o tamanho do vetor
		System.out.println("tamanho do vetor: " + vetorNumeros.length);
	}

}
