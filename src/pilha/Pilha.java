package pilha;

public class Pilha {
	//Atributos
	private int vetor[] = new int[100];
	private int topo = 0;
	
	//Métodos
	void push(int valor) {
		vetor[topo++] = valor;
	}
	
	int pop() {
		return vetor[--topo];
	}
	
	int top() {
		return vetor[topo-1];
	}
	
	boolean isEmpty() {
		if (topo == 0) {
			return true;
		}
		else {
			return false;
		}
	}
	
	int size() {
		return topo;
	}
}