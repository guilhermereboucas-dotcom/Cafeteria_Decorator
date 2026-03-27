package Decorator.Decoradores;

import Decorator.Bebida;

public class CanelaDecorator implements Bebida {

    private Bebida bebida;

    public CanelaDecorator(Bebida bebida) {
        this.bebida = bebida;
    }

    @Override
    public String getDescricao() {
        return bebida.getDescricao() + " + canela";
    }

    @Override
    public double getPreco() {
        return bebida.getPreco() + 1.5;
    }
}
