package dominio;
public class Triangulo extends Figura {
    protected double lado1;
    protected double lado2;
    protected double lado3;

    public Triangulo(Punto2D centro, double lado1, double lado2, double lado3){
        super(centro);
        this.lado1=lado1;
        this.lado2=lado2;
        this.lado3=lado3;
    }
    public double area(){
        double s = (lado1 + lado2 + lado3) / 2.0;   // semiperímetro
        return Math.sqrt(s * (s - lado1) * (s - lado2) * (s - lado3));
    }
    public double perímetro(){
        return lado1+lado2+lado3;
    }
    public String toString(){
        return "Triángulo: [Centro: " +centro +", lado 1:" +lado1 + ", lado 2: " +lado2 +",lado 3:" +lado3 +"]";
    }
    
    
    }

