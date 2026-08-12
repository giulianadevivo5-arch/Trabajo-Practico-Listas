
public class Nodo {

	
	private Object dato;
	private Nodo proximo;
	
	public Nodo() {
		//y el dato?
	}

	public Object getDato() {
		
	   return this.dato; 
	}
	
	public Nodo getProximo(){
		
		return this.proximo;
		
	}
	
	public void setDato(Integer dato) {
		
		 this.dato = dato; 
		
	}
	
	public void setProximo(Nodo proximo) {
		
		this.proximo = proximo; 
		
	}
	
	
}


