package AulaSemana3;

public class Carro extends veiculos{
	
	
	public Carro(String marca, String cor) {
		super(marca, cor);
		// TODO Auto-generated constructor stub
	}

	public void iniciar() {
    super.iniciar();
	System.out.println("o carro está iniciando");
	}
	
}
