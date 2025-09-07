package view;

import controller.PilhaIntController;
import model.PilhaInt;

public class Main {

	public static void main(String[] args)throws Exception {
		
		PilhaInt p1 = new PilhaInt();
		PilhaInt p2 = new PilhaInt();
		PilhaInt p3 = new PilhaInt();
		
		
		PilhaIntController pc = new PilhaIntController(p1, p2, p3);
		
		pc.exibePilha(p1, p2, p3);
	}

}
