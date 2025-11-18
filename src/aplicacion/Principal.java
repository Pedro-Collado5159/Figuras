package aplicacion;
import dominio.*;
public class Principal {
    public static void main(String []args){
        Circulo c1=new Circulo(new Punto2D(0,0),2);
        System.out.println(c1+"\nArea: " +c1.area() +"\tPerímetro: " +c1.perímetro() );
        Figura c2=new Circulo(new Punto2D(3,5),5);
        System.out.println(c2+"\nArea: " +c2.area() +"\tPerímetro: " +c2.perímetro() );
        
        Figura c3=new Cuadrado(new Punto2D(2,2),9);
        System.out.println(c3+"\nArea: " +c3.area() +"\tPerímetro: " +c3.perímetro() );

        Figura c4=new Triangulo(new Punto2D(0,0),3,9,8);
        System.out.println(c4+"\nArea: " +c4.area() +"\tPerímetro: " +c4.perímetro() );

         Figura c5=new Rectangulo(new Punto2D(9,8),8,9);
        System.out.println(c5+"\nArea: " +c5.area() +"\tPerímetro: " +c5.perímetro() );

         Figura c6=new Trapecio(new Punto2D(0,8),9,8,5);
        System.out.println(c6+"\nArea: " +c6.area() +"\tPerímetro: " +c6.perímetro() );
    }



}

    





