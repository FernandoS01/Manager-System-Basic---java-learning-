import Model.Manager;
import Model.Users;
import Model.Attendant;
import Model.Salesman;

public class App {
    private static String message;


    public static void main(String[] args){
        Users manager = new Manager("Juliana","pequenajuo@gmail.com","#M@muth#123",true);
        Users salesman = new Salesman("Angêlo", "naotomedivertindo@hotmail.com", "eunãotofeliz", false);
        Users attendant = new Attendant("Nai", "eotdah@gmail.com", "tdaheautismo", false);
      
        finances(attendant, 1000);
        System.out.printf("%s \n",message);
        finances(salesman, 2000);
        System.out.printf("%s \n",message);

       
        adminitratorServices(manager);
        System.out.printf("%s \n", adminitratorServices(attendant));
        System.out.printf("%s \n", adminitratorServices(manager));
        
    } 
    public static void finances(Users user,double value){
        switch (user) {
            case Salesman salesman -> message = salesman.makeSell(value); 
            case Attendant attendant -> message = attendant.receiveSales(value);
            default -> message = "Objeto invalido";
        }
    }
    public static double adminitratorServices(Users user){
        double value;
        switch (user) {
            case  Attendant attendant-> value = attendant.closeTheBill() ; 
            case Manager manager -> value = manager.generateFinancialReports();
            default -> value = 0;
        }
        return value;
    }
}
