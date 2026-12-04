import java.util.Arrays;
import java.util.Scanner;



class Alumno{
	private String nombre;
	private int edad, promedioSemestral;
	private int[]calificacionesSemestral;
	
	
	
	public String getNombre() {
		return nombre;
	}

	public int getEdad() {
		return edad;
	}

	public int getPromedioSemestral() {
		return promedioSemestral;
	}

	public int[] getCalificacionesSemestral() {
		return calificacionesSemestral;
	}

	public Alumno(String nombre, int edad, int[]calificaciones) {
		this.calificacionesSemestral=calificaciones;
		this.edad=edad;
		this.nombre=nombre;
	}
	
	public int promedioSemestral() {
		int suma=0, promedio=0;
		for(int i=0; i<calificacionesSemestral.length; i++) {
			suma+=calificacionesSemestral[i];
		}
		promedio=suma/calificacionesSemestral.length;
		return promedio;
	}

	@Override
	public String toString() {
		return "--------------------------------------"+"\n"+"Nombre: " + nombre +"\n"+ "Edad=" + edad +"\n"+ "Promedio Semestral: " + promedioSemestral
				+"\n"+ "Calificaciones Semestrales: " + Arrays.toString(calificacionesSemestral) + "\n"+"--------------------------------------";
	}
	
	
	
}

class Nodo{
	private Alumno dato;
	private Nodo nodoIzquierdo;
	private Nodo nodoDerecho;
	
	public Nodo(Alumno dato) {
		this.dato=dato;
	}
	
	
	public Alumno getDato() {
		return dato;
	}
	public void setDato(Alumno dato) {
		this.dato= dato;
	}
	public Nodo getNodoIzquierdo() {
		return nodoIzquierdo;
	}
	public void setNodoIzquierdo(Nodo nodoIzquierdo) {
		this.nodoIzquierdo = nodoIzquierdo;
	}
	public Nodo getNodoDerecho() {
		return nodoDerecho;
	}
	public void setNodoDerecho(Nodo nodoDerecho) {
		this.nodoDerecho = nodoDerecho;
	}

}

class ArbolesBinarios{
	private Nodo raiz;
	
	public Nodo getRaiz(){
		return raiz;
	}
	
	public void crearArbol() {
		raiz=null;
	}
	
	public void agregar(Alumno dato) {
		Nodo nuevoNodo=new Nodo(dato);
		
		if(raiz==null) {
			
			raiz=nuevoNodo;
			
			System.out.println("Raiz agregada!");
			
		}else{
			
			Nodo nodoPadre, nodoActual=raiz;
			
			while(nodoActual!=null) {
				
				nodoPadre=nodoActual;
				
				if(dato.getPromedioSemestral()<=nodoActual.getDato().getPromedioSemestral()) {
					
					nodoActual=nodoActual.getNodoIzquierdo();
						
					if(nodoActual==null) {
							
						nodoPadre.setNodoIzquierdo(nuevoNodo);
						}
						
				}else { 
					
					nodoActual=nodoActual.getNodoDerecho();
					
					if(nodoActual==null) {
						nodoPadre.setNodoDerecho(nuevoNodo);
					}
				}	
			}
		}
	}
}

class AnalisisDeDatos{
	
	public void mostrarInformacion(Nodo nodoActual) {
		;
		
		if(!(nodoActual==null)) {
			System.out.println(nodoActual.getDato().toString());
			mostrarInformacion(nodoActual.getNodoIzquierdo());
			mostrarInformacion(nodoActual.getNodoDerecho());
		}	
	}
		
	
	public void mostrarDatosPorPromedio(Nodo nodoActual, int promedio) {
		
		
		if(!(nodoActual==null)) {
			
			if(nodoActual.getDato().getPromedioSemestral()== promedio) {
				
				System.out.println(nodoActual.getDato().toString());
			}
			mostrarDatosPorPromedio(nodoActual.getNodoIzquierdo(),promedio);
			mostrarDatosPorPromedio(nodoActual.getNodoDerecho(),promedio);
		
		}
	}
	
	public void mostrarPorRangoDePromedio(Nodo nodoActual, int inicio, int limite) {
		
		if(!(nodoActual==null)) {
			
			if(nodoActual.getDato().getPromedioSemestral()>=inicio && nodoActual.getDato().getPromedioSemestral()<=limite) {
				
				System.out.println(nodoActual.getDato().toString());
			}
			mostrarPorRangoDePromedio(nodoActual.getNodoIzquierdo(),inicio, limite);
			mostrarPorRangoDePromedio(nodoActual.getNodoDerecho(),inicio, limite);
		
		}
		
	}
}


public class ExamenArboles {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		ArbolesBinarios ab=new ArbolesBinarios();
		AnalisisDeDatos add=new AnalisisDeDatos();
		Alumno a;
		
		System.out.println("/////////////// Calificaciones de los Alumnos /////////////////");
		int opcion=0;
		do {
		
		System.out.println("==== MENU DE OPERACIONES ====");
		System.out.println("1) Agregar alumno");
		System.out.println("2) Mostrar alumnos");
		System.out.println("3) Mostrar los datos de los alumnos de un PROMEDIO");
		System.out.println("4) Mostrar los datos de los alumnos de un RANGO DE PROMEDIO");
		System.out.println("5) Salir");
		System.out.println("Elige una opcion: ");
		opcion=sc.nextInt();
		
		switch(opcion) {
		case 1:
			sc.nextLine();
			System.out.println("Nombre: ");
			String nombre=sc.nextLine();
			
			System.out.println("Edad: ");
			int edad=sc.nextInt();
			
			System.out.println("Cantidad de calificaciones semestrales que deseas ingresar: ");
			int tam=sc.nextInt();
			
			int[]calificacionesS=new int[tam];
			
			for(int i=0; i<calificacionesS.length; i++) {
				System.out.println("Calificacion "+(i+1)+": ");
				calificacionesS[i]=sc.nextInt();
			}
			
			a=new Alumno(nombre,edad,calificacionesS);
			ab.agregar(a);
			
		break;
		case 2:
			
			add.mostrarInformacion(ab.getRaiz());
		break;
		case 3:
			System.out.println("Promedio: ");
			int promedio=sc.nextInt();
			add.mostrarDatosPorPromedio(ab.getRaiz(), promedio);
		break;
		case 4:
			System.out.println("Ingresa el rango");
			System.out.println("inicio: ");
			int inicio=sc.nextInt();
			System.out.println("Limite: ");
			int limite=sc.nextInt();
			add.mostrarPorRangoDePromedio(ab.getRaiz(),inicio, limite);
		break;
		case 5:
			System.out.println("Saliendo...");
		break;
		default:
			System.out.println("opcion no valida");
		}
		}while(opcion!=5);
	}

}
