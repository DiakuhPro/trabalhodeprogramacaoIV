
package com.medico;


public class BeanMedico {
    
    int id;
    private String nome;
    private String crm;
    private String genero;
    private String especialidade;
    private String telefone;
    private String email;

    public BeanMedico(int id, String nome, String crm, String genero, String especialidade, String telefone, String email) {
        this.id=id;
        this.nome = nome;
        this.crm = crm;
        this.genero = genero;
        this.especialidade = especialidade;
        this.telefone = telefone;
        this.email = email;
        
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCrm() {
        return crm;
    }

    public void setCrm(String crm) {
        this.crm = crm;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
    
    
}
