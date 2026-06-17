package modelo;

public class Logaritmo extends Nodo {

    private Nodo argumento;

    public Logaritmo(Nodo argumento) {
        this.argumento = argumento;
    }

    @Override
    public Nodo derivar() {

        return new Multiplicacion(
                argumento.derivar(),
                new Potencia(argumento, -1)
        );
    }

    @Override
    public String mostrar() {
        return "log(" + argumento.mostrar() + ")";
    }

    @Override
    public Nodo simplificar() {
        return this;
    }
}
