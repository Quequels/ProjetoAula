package pooPolimorfismo;

public class TestaClasse {

		public static void main(String[] args) {
			
			//Pessoa p = new Pessoa("Maria", 18);
			TriAtleta t = new TriAtleta("Eliane",26,400);
			
			TriAtleta t2 = new TriAtleta("João",30,12);
			t2.competicoesConcluidas();
			t2.competicoesConcluidas(8);
			
			TriAtleta t3 = new TriAtleta("Jessica",22);
			
			//t.setNome("Queren");
			//System.out.println(t.getNome());
			
			t.visualizar();
			//System.out.println(t.caminhar());
			
		//	p.visualizar();

		}

	}