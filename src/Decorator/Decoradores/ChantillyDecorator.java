package Decorator.Decoradores;

import Decorator.Bebida;

public class ChantillyDecorator implements Bebida {

    private Bebida bebida;

    public ChantillyDecorator(Bebida bebida) {
        this.bebida = bebida;
    }

    @Override
    public String getDescricao() {
       return bebida.getDescricao() + " + chantilly";
    }

    @Override
    public double getPreco() {
       return bebida.getPreco() + 3.0;
    }
}
