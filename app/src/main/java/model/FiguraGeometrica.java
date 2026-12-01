package model;

public abstract class FiguraGeometrica {
    public abstract double calcularArea();
    public void validarMedida(double alto, double ancho) {
        if (alto <= 0 && ancho<=0) {
            throw new IllegalArgumentException("El valor del alto y ancho debe ser mayor a 0.");
        }
    }
}
