package biblioteca;

public class Revista extends ItemBiblioteca {
	private int edicao;

	public Revista(int codigo, String titulo, int edicao) {
		super(codigo, titulo);
		this.edicao = edicao;
	}

	public int getEdicao() {
		return edicao;
	}

	@Override
	public int prazo() {
		return 7;
	}

	@Override
	public double multa() {
		return 1.00;
	}
}
