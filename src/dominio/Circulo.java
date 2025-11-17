package dominio;
public class Circulo extends Figura{
    protected double radio;
    public Circulo(Punto2D centro, double radio){
        super(centro);
        this.radio= radio;
    }
    public double area(){
        return Math.PI*radio*radio;
    }
    public double perímetro(){
        return 2*Math.PI*radio;
    }
    public String toString(){
        return "Círculo: [Centro:" +centro +", radio:" +radio + "]"; 
    }

}
