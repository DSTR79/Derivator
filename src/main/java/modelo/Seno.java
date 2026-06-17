package modelo;

public class Seno extends Nodo {

    private Nodo argumento;

    public Seno(Nodo argumento) {
        this.argumento = argumento;
    }

    @Override
    public Nodo derivar() {

        return new Multiplicacion(
                new Coseno(argumento),
                argumento.derivar()
        );
    }

    @Override
    public String mostrar() {
        return "sin(" + argumento.mostrar() + ")";
    }

    @Override
    public Nodo simplificar() {
        return this;
    }
}
