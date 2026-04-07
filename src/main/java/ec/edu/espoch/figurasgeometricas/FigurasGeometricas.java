package ec.edu.espoch.figurasgeometricas;


public class FigurasGeometricas {

    public static void main(String[] args) {
        System.out.println("Datos Cuadrado");
        
        Cuadrado cuadrado = new Cuadrado(2);
        float area = cuadrado.calcularArea();
        float perimetro = cuadrado.calcularPerimetro();
        System.out.println("Area: "+ area);
        System.out.println("Perímetro: "+perimetro);
        
        
        System.out.println("Datos Rectángulo");
        
        Rectangulo rectangulo = new Rectangulo(4.3f, 5.2f);
        float areaRec = rectangulo.calcularArea();
        float alturaRec = rectangulo.calcularPerimetro();
        System.out.println("Area: "+areaRec);
        System.out.println("Altura: "+alturaRec);
        
        System.out.println("Datos del Círculo ");
        
        Circulo circulo = new Circulo(8);
        float areaCir = circulo.calcularArea();
        float perimetroCir = circulo.calcularPerimetro();
        System.out.println("Area: "+areaCir);
        System.out.println("Perimetro: "+perimetroCir);
        
    }
    
}
