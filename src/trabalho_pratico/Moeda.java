package trabalho_pratico;

public abstract class Moeda {
	public double valor;

	Moeda(double valor){
		this.valor = valor;
	}
	
	public String toString() {
		return "valor:"+ valor;
	}

	abstract void info();
	
	abstract double converterParaReal();
	
}