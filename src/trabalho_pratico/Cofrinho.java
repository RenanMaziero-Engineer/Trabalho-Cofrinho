package trabalho_pratico;

import java.util.ArrayList;

public class Cofrinho {
	private ArrayList<Moeda> listaMoedas = new ArrayList<Moeda>(); 
	
	public ArrayList<Moeda> getListaMoedas() {
		return listaMoedas;
	}

	public void setListaMoedas(ArrayList<Moeda> listaMoedas) {
		this.listaMoedas = listaMoedas;
	}
	//Adiciona moedas no cofrinho.
	public void add(Moeda m) {
		listaMoedas.add(m);
	}
	//Percorre cada moeda em listaMoedas, e as imprime na tela.
	public void listagemMoedas() {
		for(Moeda m : listaMoedas) {
			System.out.println(m);
		}
	}
	//Recebe o valor que será removido por parametro, e remove na listaMoedas.
	public  void removeMoedas(Moeda m) {
		listaMoedas.remove(m);
	}
	//Precorre cada moeda na listaMoedaco e converte cada uma para o valor em Real e soma o total.
	public void totalConvertido() {
		double total1 = 0;
		for(Moeda m : listaMoedas) {
		double total = m.converterParaReal();
		total1+= total;
		}
		
		System.out.println("total convertido: "+ total1);
	}
}














