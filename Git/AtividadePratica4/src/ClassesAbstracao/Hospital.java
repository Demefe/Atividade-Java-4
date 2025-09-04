package ClassesAbstracao;

public class Hospital {
	public String nomePaciente;
	public String endereco;
	public int capacidadePessoa;
	public int quantidadeMedico;
	public boolean emAtendimento;
	
	public void MedicosDisponiveis() {
		this.quantidadeMedico = 5;
	}
}
