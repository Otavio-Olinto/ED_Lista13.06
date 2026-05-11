package view;

import otavioolinto.Lista;
import controller.PlayerController;
import model.Musica;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		// Criando a Lista de musicas
		Lista<Musica> lista = new Lista<>(Musica.class);
		
		// Instanciando os métodos da classe PlayerController
		PlayerController metodo = new PlayerController();
		
		// Criando o método de leitura 
		Scanner ler = new Scanner(System.in);
		
		// Criando o buffer de leitura
		StringBuffer buffer = new StringBuffer();
		
		int opc = 0;
			
		do {
			
			try {
				
				System.out.println("Escolha a opção desejada:\n"+
								   "1 - Adicionar músicas à playlist\n"+
								   "2 - Remover músicas da playlist\n"+
								   "3 - Tocar playlist\n"+
								   "9 - Sair");
				
				opc = Integer.parseInt(ler.nextLine());
			
				switch(opc) {
				
					case 1:
						System.out.print("\nQual o nome da Música?: ");
						buffer.append(ler.nextLine());
						buffer.append(";");
						System.out.print("\nE o nome do autor?: ");
						buffer.append(ler.nextLine());
						buffer.append(";");
						System.out.print("\nQual é a duração desta música em minutos?: ");
						buffer.append(ler.nextLine());
						
						String musica = buffer.toString();		
						
						// Limpando o Buffer;
						buffer.setLength(0);
							
						metodo.adicionarMusica(lista, musica);
						break;
						
					case 2:
						System.out.print("Digite a posição da música que deseja remover: ");
						int posicao = Integer.parseInt(ler.nextLine());
						
						metodo.removerMusica(lista, posicao);
						break;
						
					case 3:
						metodo.executarPlayList(lista);
						break;
						
					case 9:
						System.out.println("Saindo!\n");
						break;
						
					default:
						System.out.println("Opção Inválida!\n");
						break;
				}
				
			}catch(Exception exc) {
				
				System.err.println(exc.getMessage());
			}	
				
		}while(opc!=9);
		
		ler.close();
	}

}
