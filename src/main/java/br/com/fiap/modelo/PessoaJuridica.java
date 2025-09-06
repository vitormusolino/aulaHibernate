package br.com.fiap.modelo;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
public class PessoaJuridica extends Pessoa{

    private String cpnj;
    private String racaoSocial;

    public String getCpnj() {
        return cpnj;
    }

    public void setCpnj(String cpnj) {
        this.cpnj = cpnj;
    }

    public String getRacaoSocial() {
        return racaoSocial;
    }

    public void setRacaoSocial(String racaoSocial) {
        this.racaoSocial = racaoSocial;
    }
}
