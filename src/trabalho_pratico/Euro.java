package trabalho_pratico;

public class Euro extends Moeda {

	Euro(double valor){
		super(valor);
		this.valor = valor;
	}

	public String toString() {
		return "Euro:"+ valor;
	}
	
	public void info() {
		System.out.println("Euro: "+ valor);
	}
	//Converte a moeda Euro em Real.
	public double converterParaReal() {
		return valor * 6.46;
	}

}