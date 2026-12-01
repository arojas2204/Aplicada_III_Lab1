package model;

public class Cuadrado extends FiguraGeometrica{
    double ancho;
    double alto;

    public Cuadrado(double ancho, double alto){
        validarMedida(alto, ancho);
        if (ancho!=alto){
            throw new IllegalArgumentException("El valor del alto y ancho de un cuadrado deben ser iguales.");
        }
        this.alto=alto;
        this.ancho=ancho;
    }
    @Override
    public double calcularArea(){
        return Math.pow(alto,2);
    }
}
