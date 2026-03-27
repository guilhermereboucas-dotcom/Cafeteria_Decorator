package Decorator.Decoradores;

import Decorator.Bebida;
import Decorator.BebidasBasicas.ChocolateQuente;

public class CaldaChocolateDecorator implements Bebida {

    private Bebida bebida;

    public CaldaChocolateDecorator(Bebida bebida){
        this.bebida = bebida;
    }
    @Override
    public String getDescricao() {
        return bebida.getDescricao() +" + calda de chocolate";
    }

    @Override
    public double getPreco() {
        return bebida.getPreco() + 2.5;

    }
}
