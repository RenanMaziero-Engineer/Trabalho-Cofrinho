package trabalho_pratico;

public class Real extends Moeda {

	Real(double valor){
		super(valor);
		this.valor = valor;
	}

	public String toString() {
		return "Real:"+ valor;
	}
	
	public void info() {
		System.out.println("Real: "+ valor);
	}
	//retorna o valor de Real. 
	public double converterParaReal() {
		return valor;
	}

}