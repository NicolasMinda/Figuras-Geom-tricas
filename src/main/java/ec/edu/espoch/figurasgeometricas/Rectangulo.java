
package ec.edu.espoch.figurasgeometricas;


public class Rectangulo {
    //Atributos
    public float base;
    public float altura;
    
    //constructores

    public Rectangulo(float base, float altura) {
        this.base = base;
        this.altura = altura;
    }
    
    //Métodos 
    
    public float calcularArea(){
        
        return base * altura;
    }
    
    public float calcularPerimetro(){
        
        return 2 * (base + altura);
    }
}
