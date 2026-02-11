package Model;

import Interfaces.SalesmanInterface;

public final class Salesman extends Users implements SalesmanInterface {
    private double sales;
    public Salesman(String name, String email, String senha, boolean isAdm){
        super(name,email,senha,isAdm);
    };
    @Override
    public String makeSell(double sale){
        this.sales += sale;
        return "Venda realizada com sucesso!";
    };
}
