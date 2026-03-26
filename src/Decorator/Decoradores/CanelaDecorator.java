package Decorator.Decoradores;

import Decorator.Bebida;

public class CanelaDecorator implements Bebida {

    private Bebida bebida;

    public CanelaDecorator(Bebida bebida) {
        this.bebida = bebida;
    }

    @Override
    public String getDescricao() {
        return " + canela";
    }

    @Override
    public double getPreco() {
        return 1.5;
    }
}
