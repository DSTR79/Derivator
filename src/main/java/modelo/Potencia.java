package modelo;

public class Potencia extends Nodo {

    private Nodo base;
    private int exponente;

    public Potencia(Nodo base, int exponente) {
        this.base = base;
        this.exponente = exponente;
    }

    @Override
    public Nodo derivar() {

        return new Multiplicacion(
                new Constante(exponente),
                new Potencia(base, exponente - 1)
        );
    }

    @Override
    public String mostrar() {
        return "(" + base.mostrar() + "^" + exponente + ")";
    }

    @Override
    public Nodo simplificar() {

        Nodo b = base.simplificar();

        if (exponente == 1) {
            return b;
        }

        if (exponente == 0) {
            return new Constante(1);
        }

        return new Potencia(b, exponente);
    }
}