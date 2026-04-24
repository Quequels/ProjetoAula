package introducao;

public class variaveisConstantes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Variaveis
				int idade = 25;
				String nome = "Lilian";
				float graus = 20.0f;	// float -> ponto flutuante
				boolean resposta;		// boolean -> logicio true/false
				
				// Constantes - Por boas práticas colocamos em maiúsculas
				final int QUANTIDADE = 50;
				final String TURMA = "Turma 84";
				final double AREA = 3.1415;
				
				System.out.println(nome);	// printf -> não pula linha
				System.out.println(QUANTIDADE);
				System.out.println(graus);
	}

}
