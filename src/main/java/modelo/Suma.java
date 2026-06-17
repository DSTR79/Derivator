package modelo;

public class Suma extends Nodo{

    private Nodo izquierda;
    private Nodo derecha;

    public Suma(Nodo izquierda, Nodo derecha){

        this.izquierda = izquierda;
        this.derecha = derecha;

    }

    @Override
    public Nodo derivar(){
        return new Suma(
                izquierda.derivar(),
                derecha.derivar()
        );
    }

    @Override
    public String mostrar(){
        return "(" + izquierda.mostrar() + " + " + derecha.mostrar() + ")";
    }

    @Override
    public Nodo simplificar() {

        Nodo izq = izquierda.simplificar();
        Nodo der = derecha.simplificar();

        if (izq instanceof Constante c1 && c1.mostrar().equals("0")) {
            return der;
        }

        if (der instanceof Constante c2 && c2.mostrar().equals("0")) {
            return izq;
        }

        return new Suma(izq, der);
    }

}
