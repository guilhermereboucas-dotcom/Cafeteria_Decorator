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
        cafe = new LeiteExtraDecorator(cafe);
        System.out.println("Bebida: " + cafe.getDescricao());
        System.out.println("Preço: " + cafe.getPreco());

        Bebida capuccino = new Capuccino();
        capuccino = new ChantillyDecorator(capuccino);
        capuccino = new CanelaDecorator(capuccino);
        System.out.println("Bebida: " + capuccino.getDescricao());
        System.out.println("Preço: " + capuccino.getPreco());

        Bebida chocolateQuente = new ChocolateQuente();
        chocolateQuente = new LeiteExtraDecorator(chocolateQuente);
        chocolateQuente = new ChantillyDecorator(chocolateQuente);
        chocolateQuente = new CaldaChocolateDecorator(chocolateQuente);
        System.out.println("Bebida: " +  chocolateQuente.getDescricao());
        System.out.println("Preço: " + chocolateQuente.getPreco());
    }

}

