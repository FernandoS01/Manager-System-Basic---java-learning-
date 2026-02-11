package Model;

import Interfaces.ManagerInterface;

public final class Manager extends Users implements ManagerInterface {
    private double values = 1000;
    public Manager(String name, String email, String senha, boolean isAdm){
        super(name,email,senha, isAdm);
    }
    
    @Override
    public double generateFinancialReports(){
        return this.values;
    };
}
