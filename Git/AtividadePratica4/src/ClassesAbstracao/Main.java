package ClassesAbstracao;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		
		Escola aluno1 = new Escola();
		aluno1.MatricularAluno();
		System.out.print("Aluno " + aluno1.nomeAluno + " matriculado!\n");
		
		System.out.println(" ------------------------- "); //Apenas separar os Métodos de Diferentes Classes
		
		Universidade alunoU1 = new Universidade();
		alunoU1.VisualizarStatusAluno("Davi", "Fatec", 2); //Entrada direto com Parâmetros para Diferenciar
		
		System.out.println(" ------------------------- "); //Apenas separar os Métodos de Diferentes Classes
		
		Hospital paciente1 = new Hospital();
		paciente1.emAtendimento = true;
		paciente1.nomePaciente = "Manito Paciente Doente\n";
		System.out.print(paciente1.nomePaciente);
		System.out.print("Em atendimento? " + paciente1.emAtendimento);
		
	}

}
