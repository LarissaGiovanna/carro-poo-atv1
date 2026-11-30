package br.edu.cs.poo.ac.seguro.daos;

import br.edu.cesarschool.next.oo.persistenciaobjetos.CadastroObjetos;
import br.edu.cs.poo.ac.seguro.entidades.Registro;

public abstract class DAOGenerico <T extends Registro> {
	private CadastroObjetos cadastro;

	public abstract Class getClasseEntidade();

	DAOGenerico(CadastroObjetos cadastro) {
		cadastro = new CadastroObjetos((getClasseEntidade()));
		this.cadastro = cadastro;
	}

	public Registro buscar(String id){
		return null;
	}
	public boolean incluir (T registro){
		return false;
	}

	public boolean alterar (T registro){
		return false;
	}

	public boolean excluir (String id){
		return false;
	}
	public Registro[] buscarTodos(){
		return null;
	}
}
