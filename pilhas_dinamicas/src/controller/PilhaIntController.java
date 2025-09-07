package controller;

import model.PilhaInt;

public class PilhaIntController {

	private PilhaInt p1;
	private PilhaInt p2;
	private PilhaInt p3;
	
	public PilhaIntController(PilhaInt p1, PilhaInt p2, PilhaInt p3) {
		this.p1 = p1;
		this.p2 = p2;
		this.p3 = p3;
		
		preenchePilha(p1,p2,p3);
		
	}
	
	public void preenchePilha(PilhaInt p1, PilhaInt p2, PilhaInt p3) {
		
		p1.push(40);
		p1.push(30);
		p1.push(25);
		p1.push(10);
		
		p2.push(34);
		p2.push(60);
		p2.push(28);
		p2.push(15);
		
		p3.push(20);
		p3.push(35);
		
	}
	
	
	public void exibePilha(PilhaInt p1, PilhaInt p2, PilhaInt p3)throws Exception {
		
		PilhaInt a1 = new PilhaInt();
		PilhaInt a2 = new PilhaInt();
		
		int pop;

		
		while(!p1.isEmpty() && !p2.isEmpty()) {

			pop = p1.pop();
			a1.push(pop);
			
			pop = p2.pop();
			a1.push(pop);
			
		}
		
		while(!p3.isEmpty()) {
		
			pop = p3.pop();
			a1.push(pop);
			
		}
		
		while(!a1.isEmpty()) {
			pop = a1.pop();
			a2.push(pop);
			
		}
		
		for(int i = 0; i < 4; i++) {
			System.out.println("Elemento removido: " + a2.pop());
		}
		
		
		System.out.println("Elementos finais da pilha (a2)");
		while(!a2.isEmpty()) {
			System.out.println(a2.pop());
		}
	
	
	}	
	
	
	
	
}
