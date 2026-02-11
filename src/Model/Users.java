package Model;

public sealed abstract class Users permits Manager, Attendant, Salesman {
    private String name; 
    private String email;
    private String senha;
    private boolean isAdm;

    public Users(String name, String email, String senha, boolean isAdm){
        this.name = name;
        this.email = email;
        this.senha = senha; 
        this.isAdm = isAdm;
    };
    public String getName(){
        return this.name;
    };
    public String getEmail(){
        return this.email;
    };
    public String getSenha(){
        return this.senha;
    };
    public boolean getAdmPermission(){
        return this.isAdm;
    };
    public String setName(String name){
        this.name = name;
        return "O nome foi alterado com sucesso!";
    };
    public String setEmail(String email){
        this.email = email;
        return "O email foi alterado com sucesso!";
    };
    public String setSenha(String senha){
        this.senha = senha;
        return "A senha foi alterada com sucesso!";
    };
    public String setAdmPermission(){
        this.isAdm = !this.isAdm;
        if(this.isAdm){
            return "Você agora é um administrador!";
        }
        return "Você não é mais um administrador!";
    };
    public void salesConsult(){};
    public void login(){};
    public void logoff(){};
}
