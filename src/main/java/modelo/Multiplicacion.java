package modelo;

public class Multiplicacion extends Nodo {

    private Nodo izquierda;
    private Nodo derecha;

    public Multiplicacion(Nodo izquierda, Nodo derecha) {
        this.izquierda = izquierda;
        this.derecha = derecha;
    }

    @Override
    public Nodo derivar() {

        Nodo izquierdaDerivada = izquierda.derivar();
        Nodo derechaDerivada = derecha.derivar();

        return new Suma(
                new Multiplicacion(izquierdaDerivada, derecha),
                new Multiplicacion(izquierda, derechaDerivada)
        );
    }

    @Override
    public String mostrar() {
        return "(" + izquierda.mostrar() + " * " + derecha.mostrar() + ")";
    }

    @Override
    public Nodo simplificar() {

        Nodo izq = izquierda.simplificar();
        Nodo der = derecha.simplificar();

        if (izq instanceof Constante c1 && c1.mostrar().equals("0") ||
                der instanceof Constante c2 && c2.mostrar().equals("0")) {
            return new Constante(0);
        }

        if (izq instanceof Constante c3 && c3.mostrar().equals("1")) {
            return der;
        }

        if (der instanceof Constante c4 && c4.mostrar().equals("1")) {
            return izq;
        }

        return new Multiplicacion(izq, der);
    }
}
