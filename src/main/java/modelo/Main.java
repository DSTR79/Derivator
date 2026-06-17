package modelo;

public class Main {

    public static void main(String[] args) {

        Nodo x = new Variable();

        Nodo expr = new Logaritmo(new Potencia(x, 2));

        Nodo derivada = expr.derivar().simplificar();

        System.out.println("Original: " + expr.mostrar());
        System.out.println("Derivada: " + derivada.mostrar());
    }
}