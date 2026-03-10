package Produto;

public class Main {

    public static void main(String[] args) {

        // Produto com preço válido
        Produto p1 = new Produto("Notebook", 3500.0);

        // Produto com preço negativo (vai mostrar mensagem)
        Produto p2 = new Produto("Mouse", -50.0);

    }
}