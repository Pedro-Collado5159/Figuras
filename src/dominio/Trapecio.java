package dominio;
public class Trapecio extends Figura {
    protected double base_mayor;
    protected double base_menor;
    protected double altura_2;

    public Trapecio(Punto2D centro, double base_mayor, double base_menor, double altura_2){
        super(centro);
        this.altura_2=altura_2;
        this.base_mayor=base_mayor;
        this.base_menor=base_menor;

    }

    public double area(){
        return ((base_mayor+base_menor)*altura_2)/2;
    }

    public double perímetro(){
        double diff = (base_mayor - base_menor) / 2.0;
        double lado = Math.sqrt(altura_2 * altura_2 + diff * diff);  // lado oblicuo del trapecio isósceles
        return base_mayor + base_menor + 2 * lado;
    }

    public String toString(){
        return "Trapecio[Centro: " +centro +", base mayor: " +base_mayor +", base menor: " +base_menor +", altura: " +altura_2 +"]";
    }

}
