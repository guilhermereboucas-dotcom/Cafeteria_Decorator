package Decorator;

import Decorator.BebidasBasicas.Cafe;
import Decorator.BebidasBasicas.Capuccino;
import Decorator.BebidasBasicas.ChocolateQuente;
import Decorator.Decoradores.CaldaChocolateDecorator;
import Decorator.Decoradores.CanelaDecorator;
import Decorator.Decoradores.ChantillyDecorator;
import Decorator.Decoradores.LeiteExtraDecorator;

public class Main {
    public static void main(String[] args) {

        Bebida cafe = new Cafe();
        LeiteExtraDecorator leiteExtraDecorator = new LeiteExtraDecorator(cafe);
        System.out.println("Bebida: " + cafe.getDescricao() + leiteExtraDecorator.getDescricao());
        System.out.println("Preço: " + (cafe.getPreco()+  leiteExtraDecorator.getPreco()));

        Bebida capuccino = new Capuccino();
        ChantillyDecorator chantillyDecorator = new ChantillyDecorator(capuccino);
        CanelaDecorator canelaDecorator = new CanelaDecorator(capuccino);
        System.out.println("Bebida: " + capuccino.getDescricao() + chantillyDecorator.getDescricao() + canelaDecorator.getDescricao());
        System.out.println("Preço: " + (capuccino.getPreco() + chantillyDecorator.getPreco() + canelaDecorator.getPreco()));

        Bebida chocolateQuente = new ChocolateQuente();
        LeiteExtraDecorator leiteExtraDecorator1 = new LeiteExtraDecorator(chocolateQuente);
        ChantillyDecorator chantillyDecorator1 = new ChantillyDecorator(chocolateQuente);
        CaldaChocolateDecorator caldaChocolateDecorator = new CaldaChocolateDecorator(chocolateQuente);
        System.out.println("Bebida: " +  chocolateQuente.getDescricao() + leiteExtraDecorator1.getDescricao() + chantillyDecorator1.getDescricao() + caldaChocolateDecorator.getDescricao());
        System.out.println("Preço: " + (chocolateQuente.getPreco() + leiteExtraDecorator1.getPreco() + chantillyDecorator1.getPreco() + caldaChocolateDecorator.getPreco()));
    }

}