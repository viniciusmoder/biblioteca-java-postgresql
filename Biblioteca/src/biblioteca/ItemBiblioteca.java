package biblioteca;

public abstract class ItemBiblioteca {
	private int codigo;
	private String titulo;
	private boolean disponivel;

	public ItemBiblioteca(int codigo, String titulo) {
		this.codigo = codigo;
		this.titulo = titulo;
		this.disponivel = true;
	}

	public int getCodigo() {
		return codigo;
	}

	public String getTitulo() {
		return titulo;
	}

	public boolean isDisponivel() {
		return disponivel;
	}

	void marcarComoEmprestado() {
		disponivel = false;
	}

	void marcarComoDisponivel() {
		disponivel = true;
	}

	public abstract int prazo();

	public abstract double multa();

	@Override
	public String toString() {
		return "Codigo: " + codigo + " | Titulo: " + titulo + " | Situacao: "
				+ (disponivel ? "disponivel" : "emprestado") + " | Prazo: " + prazo()
				+ " dias | Multa: R$ " + String.format("%.2f", multa()) + " por dia";
	}
}
