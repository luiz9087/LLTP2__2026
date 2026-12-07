import java.util.Scanner;

public class aluno {
	private int matricula;
	private String nome;
	private int grupo;
	private int subTurma;
	private String senha;

	public aluno(int matricula, String nome, int grupo, int subTurma, String senha) {
		this.matricula = matricula;
		this.nome = nome;
		this.grupo = grupo;
		this.subTurma = subTurma;
		this.senha = senha;
	}

	public int getMatricula() {
		return matricula;
	}

	public void setMatricula(int matricula) {
		this.matricula = matricula;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getGrupo() {
		return grupo;
	}

	public void setGrupo(int grupo) {
		this.grupo = grupo;
	}

	public int getSubTurma() {
		return subTurma;
	}

	public void setSubTurma(int subTurma) {
		this.subTurma = subTurma;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public String mostraInfo() {
		String senhaF = "";
		for (int i = 0; i < senha.length(); i++) {
			char Senha_ = senha.charAt(i);
			if (Character.isLetter(Senha_)) {
				senhaF = senhaF + "*";
			} else {
				senhaF = senhaF + Senha_;
			}
		}
		return "Matricula = " + getMatricula() + " nome = " + getNome() + " grupo = " + getGrupo() + " Sub turma = "
				+ getSubTurma() + " Senha = " + senhaF;
	}

	public static void main(String[] args) {
		aluno Al;
		Scanner entrada = new Scanner(System.in);
		int matricula_;
		String nome_;
		int grupo_;
		int subTurma_;
		String senha_;

		for (int i = 0; i < 3; i++) {
			System.out.println("Digite a matricula do aluno " + (i + 1) + ":");
			matricula_ = entrada.nextInt();

			System.out.println("Digite o nome do aluno " + (i + 1) + ":");
			nome_ = entrada.next();

			System.out.println("Digite o grupo do aluno " + (i + 1) + ":");
			grupo_ = entrada.nextInt();

			System.out.println("Digite a Sub Turma do aluno " + (i + 1) + ":");
			subTurma_ = entrada.nextInt();

			System.out.println("Digite a Senha do aluno " + (i + 1) + ":");
			senha_ = entrada.next();

			Al = new aluno(matricula_, nome_, grupo_, subTurma_, senha_);

			System.out.println(Al.mostraInfo());
		}
	}
}