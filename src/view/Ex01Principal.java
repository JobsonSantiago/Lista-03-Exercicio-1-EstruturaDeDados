package view;
import controller.Ex01Controller;
import javax.swing.JOptionPane;

public class Ex01Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite o número"));
		
		Ex01Controller ex = new Ex01Controller();
		System.out.println("Quantidade de digitos: "+ex.qtdDigitos(n));

	}

}
