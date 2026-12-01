package model;

public class Triangulo extends FiguraGeometrica{
    double ancho;
    double alto;

    public Triangulo(double ancho, double alto){
        validarMedida(alto, ancho);
        this.alto=alto;
        this.ancho=ancho;
    }
    @Override
    public double calcularArea(){
        return (ancho * alto)/2;
    }
}
