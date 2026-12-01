package model;

public class Circulo extends FiguraGeometrica{
    double ancho;
    double alto;

    public Circulo(double ancho, double alto){
        validarMedida(alto, ancho);
        if (ancho!=alto){
            throw new IllegalArgumentException("El valor del alto y ancho de un círculo deben ser iguales.");
        }
        this.alto=alto;
        this.ancho=ancho;
    }
    @Override
    public double calcularArea(){
        return Math.PI * Math.pow(alto,2);
    }
}
