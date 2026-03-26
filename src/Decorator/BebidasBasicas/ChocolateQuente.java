package Decorator.BebidasBasicas;

import Decorator.Bebida;

public class ChocolateQuente implements Bebida {
    @Override
    public String getDescricao() {
        return "Chocalate";
    }

    @Override
    public double getPreco() {
        return 7.0;
    }
}
