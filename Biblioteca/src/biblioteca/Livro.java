package biblioteca;

public class Livro extends ItemBiblioteca {
	private String autor;

	public Livro(int codigo, String titulo, String autor) {
		super(codigo, titulo);
		this.autor = autor;
	}

	public String getAutor() {
		return autor;
	}

	@Override
	public int prazo() {
		return 14;
	}

	@Override
	public double multa() {
		return 0.50;
	}
}
