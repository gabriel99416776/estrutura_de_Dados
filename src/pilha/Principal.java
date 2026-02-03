package pilha;

public class Principal {
	//Atributos
	
	//Métodos
	public Principal() {
		Pilha p = new Pilha();
		p.push(32);
		p.push(48);
		p.push(53);
		print(p);
	}
	
	public static void main(String[] args) {
		Principal principal = new Principal();
	}
	
	void print(Pilha p) {
		Pilha aux = new Pilha();
		
		//Transferindo da pilha p para a pilha aux
		while(!p.isEmpty()) {
			System.out.println(p.top());
			aux.push(p.pop());
		}
		
		//Devolvendo da pilha aux para a pilha p
		while(!aux.isEmpty()) {
			p.push(aux.pop());
		}
	}
	
	//Implementação dos métodos do PET-Project
	public void inserirPos(Pilha p, int info, int pos) {
		//1) Criar pilha auxiliar (aux)
		//2) Desempilhar todos os elementos de p
		//até a posição pos empilhando-os em aux
		//3) Empilhar o info
		//4) Desempilhar todos os elementos de aux
		//empilhando-os em p
	}
	
	public void removerPos(Pilha p, int info, int pos) {
		//1) Criar pilha auxiliar (aux)
		//2) Desempilhar todos os elementos de p
		//até certo posição empilhando-os em aux
		//3) Desempilhar o topo de p (ou aux!)
		//4) Desempilhar todos os elementos de aux
		//empilhando-os em p
	}
}
