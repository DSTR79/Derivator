package modelo;

public class Constante extends Nodo {

    private double valor;

    public Constante(double valor) {
        this.valor = valor;
    }

    @Override
    public Nodo derivar() {
        return new Constante(0);
    }

    @Override
    public String mostrar() {
        return String.valueOf(valor);
    }

    @Override
    public Nodo simplificar() { return this;}

}