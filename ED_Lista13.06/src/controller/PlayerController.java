package controller;

import otavioolinto.Lista;
import model.Musica;

public class PlayerController {

	public PlayerController() {
		super();
	}
	
	public void adicionarMusica(Lista<Musica> lista, String musica)throws Exception {
		
		// Criando o objeto Música
		Musica song = new Musica();
		
		String[] vetMusica = musica.split(";");
		
		song.setNome(vetMusica[0]);
		song.setNomeArtista(vetMusica[1]);
		song.setDuracao(Integer.parseInt(vetMusica[2]));
		
		lista.addLast(song);
		
	}
	
	public void removerMusica(Lista<Musica> lista, int posicao)throws Exception {
		
		lista.remove(posicao);
	}
	
	public void executarPlayList(Lista<Musica> lista)throws Exception {
		
		if(lista.isEmpty()) {
			
			throw new Exception("PlayList Vazia!\n");
		}
		
		int tamanho = lista.size();
		
		for(int cont=0; cont<tamanho; cont++) {
			
			Musica song = lista.get(cont);
			
			System.out.println("\nTocando a música:");
			System.out.println(song+"\n");
			
			int tempo = song.getDuracao()*60000;
			Thread.sleep(tempo);
		}
	}
}
