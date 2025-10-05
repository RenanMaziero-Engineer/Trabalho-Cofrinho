package trabalho_pratico;

//NOME:RenanMaziero. 

//RU:4691724.

import java.util.Scanner;

public class Principal {
	public static void main(String[] args) {
		Cofrinho c1 = new Cofrinho();
		Scanner teclado = new Scanner(System.in);	
	
	int tipo;	
		
	do {
		//Imprime para o usuário um MENU de opções do cofrinho.
		System.out.println();
		System.out.println("Cofrinho: ");
		System.out.println("1-Adicionar Moeda");
		System.out.println("2-Remover Moeda");
		System.out.println("3-Listar Moeda");
		System.out.println("4-total Convertido para Real");
		System.out.println("5-encerrar");
	
	
		tipo = teclado.nextInt();		
		//Enquanto a variável tipo for diferente do valor 5, o bloco de código será executado.
		while(tipo != 5) {
			if(tipo == 1) {
				System.out.println("Qual moeda quer adicionar? ");
				System.out.println("1-Dolar ");
				System.out.println("2-Euro ");
				System.out.println("3-Real ");
			
			
				int tipoMoeda = teclado.nextInt();
				//Adiciona a moeda do tipo Dolar no cofrinho.
				if(tipoMoeda == 1) {
					System.out.println("Adicione o valor: ");
					double valor = teclado.nextDouble();
					c1.add(new Dolar(valor));
					System.out.println("Valor adicionado: "+ valor);
				break;
				}
				//Adiciona a moeda do tipo Euro no cofrinho.
				else if(tipoMoeda == 2){
					System.out.println("Adicione o valor: ");
					double valor = teclado.nextDouble();
					c1.add(new Euro(valor));
					System.out.println("Valor adicionado: "+ valor);
				break;	
				}
				//Adiciona a moeda do tipo Real no cofrinho.
				else if(tipoMoeda == 3){
					System.out.println("adicione o valor: ");
					double valor = teclado.nextDouble();
					c1.add(new Real(valor));
					System.out.println("Valor adicionado: "+ valor);
				break;	
				}
				//Se o valor for diferente de 1,2 ou 3, imprime na tela a seguinte mensagem.
				else {
					
					System.out.println("valor não aceito, tente novamente!");
					break;	
				}
		}	
			//Remove a moeda desejada pelo usuário na listaMoedas.
			if(tipo == 2) {
				 System.out.print("Digite o valor da moeda a ser removida: ");
		         double md = teclado.nextDouble();
		         Moeda moeda = null;
		         for (Moeda m : c1.getListaMoedas()) {
		             if (m.valor == md) {
		                 moeda = m;
		                 break;
		             }
		         }
		             if (moeda != null) {
		                 c1.removeMoedas(moeda);
		             }
		      break;
		}
			
			//Imprime na tela todas as moedas adicionadas.	
			if(tipo == 3) {
				System.out.println("Listagem de moedas: ");
				c1.listagemMoedas();
			break;
			}
			
			//Imprime na tela o total das moedas convertidas.
			if(tipo == 4) {
				c1.totalConvertido();
			break;
			}
		}
			}while(tipo != 5);
		
			if(tipo == 5) {
				System.out.println("Encerrado!");
			
			}
	
	}	
	
}
		
	

	
	
	
	
	

	


