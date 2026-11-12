package biblioteca;

public class Biblioteca {
	private ItemBiblioteca[] acervo;
	private Usuario[] usuarios;
	private int quantidadeItens;
	private int quantidadeUsuarios;

	public Biblioteca() {
		acervo = new ItemBiblioteca[10];
		usuarios = new Usuario[5];
		quantidadeItens = 0;
		quantidadeUsuarios = 0;
	}

	public void cadastrarItem(ItemBiblioteca item) {
		if (quantidadeItens == acervo.length) {
			System.out.println("Cadastro recusado: o acervo esta cheio.");
			return;
		}
		acervo[quantidadeItens] = item;
		quantidadeItens++;
		System.out.println("Item cadastrado: " + item.getTitulo());
	}

	public void cadastrarUsuario(Usuario usuario) {
		if (quantidadeUsuarios == usuarios.length) {
			System.out.println("Cadastro recusado: a lista de usuarios esta cheia.");
			return;
		}
		usuarios[quantidadeUsuarios] = usuario;
		quantidadeUsuarios++;
		System.out.println("Usuario cadastrado: " + usuario.getNome() + " (limite de " + usuario.limiteItens()
				+ " itens)");
	}

	public boolean emprestar(ItemBiblioteca item, Usuario usuario) {
		if (!item.isDisponivel()) {
			System.out.println("Emprestimo recusado: \"" + item.getTitulo() + "\" nao esta disponivel.");
			return false;
		}
		if (!usuario.podeEmprestar()) {
			System.out.println("Emprestimo recusado: " + usuario.getNome() + " ja atingiu o limite de "
					+ usuario.limiteItens() + " itens.");
			return false;
		}
		item.marcarComoEmprestado();
		usuario.registrarEmprestimo();
		System.out.println("Emprestimo realizado: \"" + item.getTitulo() + "\" para " + usuario.getNome()
				+ " (devolver em " + item.prazo() + " dias).");
		return true;
	}

	public boolean devolver(ItemBiblioteca item, Usuario usuario) {
		if (item.isDisponivel()) {
			System.out.println("Devolucao recusada: \"" + item.getTitulo() + "\" nao esta emprestado.");
			return false;
		}
		if (usuario.getQuantidadeEmprestada() == 0) {
			System.out.println("Devolucao recusada: " + usuario.getNome() + " nao possui itens emprestados.");
			return false;
		}
		item.marcarComoDisponivel();
		usuario.registrarDevolucao();
		System.out.println("Devolucao realizada: \"" + item.getTitulo() + "\" por " + usuario.getNome() + ".");
		return true;
	}

	public void listarAcervo() {
		System.out.println("=== Acervo da biblioteca ===");
		if (quantidadeItens == 0) {
			System.out.println("Nenhum item cadastrado.");
			return;
		}
		for (int i = 0; i < quantidadeItens; i++) {
			System.out.println(acervo[i]);
		}
	}
}
