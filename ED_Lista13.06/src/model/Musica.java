package model;

public class Musica {

	private String nome;
	private String nomeArtista;
	private int duracao;
	
	public Musica() {
		
		this.nome = "";
		this.nomeArtista = "";
		this.duracao = 0;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public String getNome() {
		return this.nome;
	}
	
	public void setNomeArtista(String artista) {
		this.nomeArtista = artista;
	}
	
	public String getNomeArtista() {
		return this.nomeArtista;
	}
	
	public void setDuracao(int tempo) {
		this.duracao = tempo;
	}
	
	public int getDuracao() {
		return this.duracao;
	}
	
	public String toString() {
		
		return "Música: "+this.nome+" - Artista: "+this.nomeArtista+" - Duração: "+this.duracao+"min\n";
	}
}
