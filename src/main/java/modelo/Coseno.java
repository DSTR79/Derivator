package modelo;

public class Coseno extends Nodo {

    private Nodo argumento;

    public Coseno(Nodo argumento) {
        this.argumento = argumento;
    }

    @Override
    public Nodo derivar() {

        return new Multiplicacion(
                new Constante(-1),
                new Multiplicacion(
                        new Seno(argumento),
                        argumento.derivar()
                )
        );
    }

    @Override
    public String mostrar() {
        return "cos(" + argumento.mostrar() + ")";
    }

    @Override
    public Nodo simplificar() {
        return this;
    }
}