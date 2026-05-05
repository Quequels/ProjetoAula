package excecoes;

public class ExcecaoSimples extends Exception {
	
	//atributo 
	//long tipagem de numeros, aceita mais caracteres q o int
	//serialVersionUID Obrigacao pois foi uma classe herdada da exception 
	//versao da excecao
	//final n pode ser herdado
	private static final long serialVersionUID = 1L;
	
	public ExcecaoSimples() {}
	public ExcecaoSimples(String mensagem) {
		super(mensagem);
	}
	
}
