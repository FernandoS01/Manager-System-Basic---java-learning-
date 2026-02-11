package Model;

import Interfaces.AttendantInterface;

public final class Attendant extends Users implements AttendantInterface {
    private double cashRegister;
    public Attendant(String name, String email, String senha, boolean isAdm){
        super(name, email, senha, isAdm);
    };
    public String receiveSales(double sale){
        cashRegister+= sale;
        return "Conta recebida com sucesso";
    };
    public double closeTheBill(){
        return this.cashRegister;
    };
}
