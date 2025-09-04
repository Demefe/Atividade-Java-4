package ClassesAbstracao;
import java.util.Scanner;

public class Escola {
	Scanner ler = new Scanner(System.in);
	public String nomeAluno;
	public String nomeProfessor;
	public String materia;
	public int horarioAula;
	public int capacidadeAluno;
	
	public void MatricularAluno() {
		System.out.println("Digite o Nome do Aluno para Matricular: ");
		this.nomeAluno = ler.nextLine();
	}
}
