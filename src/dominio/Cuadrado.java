package dominio;
public class Cuadrado extends Figura {
    protected double lado;
    public Cuadrado(Punto2D centro, double lado){
        super(centro);
        this.lado=lado;
    }
    public double area(){
        return lado*lado;
    }
    public double perímetro(){
        return 4*lado;
    }
    public String toString(){
        return "Cuadrado:[Centro: " +centro +", lado:" +lado +"]";
    }

}
