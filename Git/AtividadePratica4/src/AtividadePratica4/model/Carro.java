package AtividadePratica4.model;

public class Carro {
	public String cor;
	public String modelo;
	public float qntTanque;
	public boolean ligado = false;
	public int velocidade = 0;
	
	public void Ligar() {
		if(ligado == false) {
			System.out.println("Carro Ligado.");
			ligado = true;
		}
		else {
			System.out.println("O Carro já está Ligado!");
		}
	}
	public void Desligar() {
		if(ligado == true) {
			System.out.println("Carro Desligado.");
			ligado = false;
		}
		else {
			System.out.println("O Carro já está Desligado!");
		}
	}
	public void Acelerar() {
		if(ligado == true) {
			System.out.println("Acelerando...");
			this.velocidade += 1;
		}
		else {
			System.out.println("O Carro está Desligado!");
			System.out.println("Ligue para Andar...");
		}
	}
	public void Frear() {
		if(ligado == true && this.velocidade > 0) {
			System.out.println("Freando...");
			this.velocidade -= 1;
		}
		else {
			System.out.println("O Carro está Parado!");
		}
	}
	public void Buzinar() {
		System.out.println("Fon fon!");
	}
}
