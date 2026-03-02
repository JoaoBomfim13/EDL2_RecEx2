package controller;

public class RemainderCalcController {

	public RemainderCalcController() {}
	
	public int remainderCalc(int a, int b) {
		if (a < b) {
			return a;
		}
		else {
			return remainderCalc(a - b, b);
		}
	}
}
