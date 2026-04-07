
package ec.edu.espoch.figurasgeometricas;
import java.lang.Math;

public class Triangulo {
    public float base;
    public float altura;
    
    //constructores

    public Triangulo(float base, float altura) {
        this.base = base;
        this.altura = altura;
    }
    
    //Métodos
    
    public float calcularArea(){
        
       return (base * altura) / 2;
    }
    
    public float calcularPerimetro(){
        
        return 0;
    }
    
    public float calcularHipotenusa(){
        
        return (float)Math.sqrt((base*base) + (altura*altura));
    }
}
