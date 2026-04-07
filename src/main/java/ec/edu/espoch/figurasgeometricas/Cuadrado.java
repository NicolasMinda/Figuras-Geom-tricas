
package ec.edu.espoch.figurasgeometricas;


public class Cuadrado {
    //Atributos
    public float longitudLados;
    
    //constructores

    public Cuadrado(float longitudLados) {
        this.longitudLados = longitudLados;
    }
    
    //Métodos 
    
    public float calcularArea(){
        
        return longitudLados * longitudLados;
    }
    
    public float calcularPerimetro(){
        
        return 4 * longitudLados;
    }
}
