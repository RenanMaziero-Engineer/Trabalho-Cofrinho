package trabalho_pratico;

public class Dolar extends Moeda {

	Dolar(double valor){
		super(valor);
		this.valor = valor;
	}

	public String toString() {
		return "Dolar:"+ valor;
	}
	
	public void info() {
		System.out.println("Dolar: "+ valor);
	}
	//Converte a moeda Dolar em Real.
	public double converterParaReal() {
		return valor * 5.00;
	}
}