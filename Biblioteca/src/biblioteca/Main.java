package biblioteca;

public class Main {

	public static void main(String[] args) {
		Biblioteca biblioteca = new Biblioteca();

		Livro livro1 = new Livro(1, "Dom Casmurro", "Machado de Assis");
		Livro livro2 = new Livro(2, "O Cortico", "Aluisio Azevedo");
		Livro livro3 = new Livro(3, "Grande Sertao: Veredas", "Guimaraes Rosa");
		Revista revista1 = new Revista(4, "Superinteressante", 245);

		biblioteca.cadastrarItem(livro1);
		biblioteca.cadastrarItem(livro2);
		biblioteca.cadastrarItem(livro3);
		biblioteca.cadastrarItem(revista1);
		System.out.println();

		Aluno aluno = new Aluno("Ana Souza");
		Professor professor = new Professor("Carlos Lima");

		biblioteca.cadastrarUsuario(aluno);
		biblioteca.cadastrarUsuario(professor);
		System.out.println();

		biblioteca.listarAcervo();
		System.out.println();

		System.out.println("=== Emprestimos da aluna ===");
		biblioteca.emprestar(livro1, aluno);
		biblioteca.emprestar(livro2, aluno);
		biblioteca.emprestar(revista1, aluno);
		biblioteca.emprestar(livro3, aluno);
		System.out.println();

		System.out.println("=== Emprestimos do professor ===");
		biblioteca.emprestar(livro3, professor);
		biblioteca.emprestar(livro1, professor);
		System.out.println();

		biblioteca.listarAcervo();
		System.out.println();

		System.out.println("=== Devolucoes ===");
		biblioteca.devolver(livro1, aluno);
		biblioteca.devolver(livro1, aluno);
		System.out.println();

		biblioteca.listarAcervo();
	}
}
