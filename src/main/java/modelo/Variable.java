package modelo;

public class Variable extends Nodo {

    @Override
    public Nodo derivar() {
        return new Constante(1);
    }

    @Override
    public String mostrar() {
        return "x";
    }

    @Override
    public Nodo simplificar() { return this; }
}