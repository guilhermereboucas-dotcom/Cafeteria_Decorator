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
        return " + calda de chocolate";
    }

    @Override
    public double getPreco() {
        return 2.5;

    }
}
