package model;

public class Rectangulo extends FiguraGeometrica{
    double ancho;
    double alto;

    public Rectangulo(double ancho, double alto){
        validarMedida(alto, ancho);
        this.alto=alto;
        this.ancho=ancho;
    }
    @Override
    public double calcularArea(){
        return alto * ancho;
    }
}
