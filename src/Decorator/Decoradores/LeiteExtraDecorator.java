package Decorator.Decoradores;

import Decorator.Bebida;

public class LeiteExtraDecorator implements Bebida {

    private Bebida bebida;

    public LeiteExtraDecorator(Bebida bebida) {
        this.bebida = bebida;
    }

    @Override
    public String getDescricao() {
        return " + leite extra";
    }

    @Override
    public double getPreco() {
        return 2.0;
    }
}
