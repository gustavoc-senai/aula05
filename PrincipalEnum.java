package aula05;

public class PrincipalEnum {
	public static void main(String[] args) {
		
		DiaSemana dia =  DiaSemana.SEGUNDA;
		System.out.println(dia);
		
		System.out.println("\nTodos os dias da semana:");
        for (DiaSemana d : DiaSemana.values()) {
            System.out.println(d);
        }
	}
}
