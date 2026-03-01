package controller;

public class Ex01Controller {

	public Ex01Controller() {
		// TODO Auto-generated constructor stub
		super();
	}
	public int qtdDigitos(int n) {
		//caso número seja negativo, converte em positivo
		if(n < 0) {
			n = n * -1;
		}	

		// a condição de parada determina que quando o numero for <10 retorna 1, 
		// pois terá apenas 1 digito
		if(n < 10) {
			return 1;
		}
		//caso contrário a função divide o número por 10 para diminuir um digito, 
		//digito esse que é somado e trará o resultado no fim de quantos o número completo possui
		else {
			return 1 + qtdDigitos(n/10);
		}
	}

}
