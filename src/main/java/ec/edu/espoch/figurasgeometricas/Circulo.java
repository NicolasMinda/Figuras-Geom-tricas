
package ec.edu.espoch.figurasgeometricas;


public class Circulo {
    //Atributos
    public float radio;
    
    //contructores

    public Circulo(float radio) {
        this.radio = radio;
    }
    
    //Métodos
    
    public float calcularArea(){
        
        return 3.1416f * (radio*radio);
    }
    
    public float calcularPerimetro(){
        
        return 2 * 3.1416f * radio;
    }
    
   
}
