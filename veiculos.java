package AulaSemana3;

public class veiculos {
private String marca;
private String cor;
public veiculos(String marca, String cor) {
	super();
	this.marca = marca;
	this.cor = cor;
}
public String getMarca() {
	return marca;
}
public void setMarca(String marca) {
	this.marca = marca;
}
public String getCor() {
	return cor;
}
public void getCor(String cor) {
	this.cor = cor;
}
public void iniciar() {
	System.out.println("veiculo iniciando");
}


}
