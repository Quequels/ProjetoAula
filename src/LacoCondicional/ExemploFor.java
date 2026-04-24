package LacoCondicional;

import java.util.Scanner;

public class ExemploFor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i, contador;
		String nome;
        Scanner leia = new Scanner(System.in);
        
        
        for(contador = 1; contador < 4; contador ++) {
        
        System.out.println("\nDigite o " +contador +"iº nome: ");
        nome = leia.nextLine();
        System.out.println("\nO "+ contador +" nome é: " + nome);
        }
        
	}

}
