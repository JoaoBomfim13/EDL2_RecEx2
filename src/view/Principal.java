package view;

import controller.RemainderCalcController;
import javax.swing.JOptionPane;

public class Principal {

	public static void main(String[] args) {
		int a = Integer.parseInt(JOptionPane.showInputDialog("Insira o valor de a"));
		int b = Integer.parseInt(JOptionPane.showInputDialog("Insira o valor de b"));
		int remainder = 0;
		
		RemainderCalcController remainderCalc = new RemainderCalcController();
		
		remainder = remainderCalc.remainderCalc(a, b);
		System.out.print(remainder);
	}
}
