package dominio;
public class Rectangulo extends Figura {
    protected double base;
    protected double altura;

    public Rectangulo(Punto2D centro, double base, double altura){
        super(centro);
        this.base=base;
        this.altura=altura;
    }
    public double area(){
        return base*altura;
    }
    public double perímetro(){
        return 2*base+2*altura;
    }
    public String toString(){
        return "Rectángulo[Centro: " +centro +", base: " +base +", altura:" +altura +"]";
    }

}
