
public abstract  class Lista {
	
	public  Lista() {
		
	}

	public abstract boolean agregar(Object elemen, int pos);
	public abstract boolean eliminar();
	public abstract boolean eliminar(int pos);
	public abstract boolean vacia();
	public abstract boolean fin();
	
	public  boolean incluye(){
		return false; 
	}
	
	public abstract void comenzar();
	public abstract Object elemento();
	public abstract Object elemento(int pos);
	public abstract Object proximo();
	public abstract int tamanio();
	
	
	

}
