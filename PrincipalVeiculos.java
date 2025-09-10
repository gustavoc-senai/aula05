package aula05;

public class PrincipalVeiculos {
	public static void main(String[] args) {
		
		System.out.println("-- VEÍCULO 1 --");
		Carro ferrari = new Carro ("00000","F1","Vermelho",2023);
		ferrari.acelerar();
		System.out.println("");
		ferrari.frear();
		System.out.println("");
		ferrari.virar();
		System.out.println("");
		ferrari.ligar();
		
		System.out.println("");
		
		System.out.println("-- VEÍCULO 2--");
		Onibus marcopolo = new Onibus ("11111","XB1","Prata",2020);
		marcopolo.acelerar();
		System.out.println("");
		marcopolo.frear();
		System.out.println("");
		marcopolo.virar();
		System.out.println("");
		marcopolo.ligar();
	}
}
