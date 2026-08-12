
public class ListaConArreglos extends Lista{

	private int actual; 
	private Object[] datos;
	private int ultimo; 
	
	public ListaConArreglos() {
		
		this.datos = new Object[10]; 
		//inicializar aca o en el atributo? 
		this.ultimo = 0; 
	}
	
	public boolean agregar(Object element, int pos) {
		
		// corrimientos? 
	}
	
	public void comenzar() {
		
		for(int i=0; i< this.ultimo; i++) {
			
			System.out.println(this.datos[i]); 
			
		}
		
	}
	
	public Object elemento() {
		
		
		//que hacemos??
	}
	
	public Object elemento(int pos) {
		
		return this.datos[pos]; 
		
	}
	
	public boolean eliminar() {
		
		//eliminar
	}
	
	public boolean eliminar(int pos) {
		
		
		if(this.datos[pos] != null) {
			
		this.datos[pos] = null; 
		
		return true;
		}
		else
		{
			return false; 
		}
	}
	
	public boolean esVacia() {
		
		if(ultimo == 0) {
			return true;
		}
		else {
			return false;
		}
	}

    public boolean fin(){
    	
    	//que es?
    	
    }

    public Object proximo() {
    	
    	return this.datos[actual + 1]; 
    	
    }
    
    public int tamanio() {
    	
    	return ultimo; 
    }









}
   
	
	
	

