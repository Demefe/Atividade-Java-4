package ClassesAbstracao;

public class Universidade {
	public String nomeUniversidade;
	public String nomeAluno;
	public int quantidadeDeCurso;
	public int quantidadeProfessor;
	public int horarioAula;
	
	public void VisualizarStatusAluno(String nomeA, String nomeU, int qntC) {
		System.out.println("Nome: " + nomeA);
		System.out.println("Nome da Universidade: " + nomeU);
		System.out.println("Quantidade de Cursos: " + qntC);
	}
}
