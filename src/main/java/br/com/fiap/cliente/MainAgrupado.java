package br.com.fiap.cliente;

import br.com.fiap.modelo.PessoaFisica;
import br.com.fiap.modelo.PessoaJuridica;
import br.com.fiap.repositorio.PessoaRepositorio;
import br.com.fiap.repositorio.PessoaRepositorioImpl;

import java.util.List;

public class MainAgrupado {

	public static void main(String[] args) {

		PessoaRepositorio repositorio = new PessoaRepositorioImpl();

		PessoaJuridica pessoa = new PessoaJuridica();
		pessoa.setRacaoSocial("Coca-Cola");
		pessoa.setCpnj("4444-55332");

		repositorio.criar(pessoa);
	}
}
