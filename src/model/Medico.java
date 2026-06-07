package model;

public class Medico{
    private String nome, especializacao;
    private int crm;

    public Medico(String nome, String especializacao, int crm){
        this.nome = nome;
        this.especializacao = especializacao;
        this.crm = crm;
    }

    public String getNome(){
        return nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }

    public String getEspec(){
        return especializacao;
    }
    public void setEspec(String especializacao){
        this.especializacao = especializacao;
    }

    public int getCrm(){
        return crm;
    }
    public void setCrm(int crm){
        this.crm = crm;
    }

}