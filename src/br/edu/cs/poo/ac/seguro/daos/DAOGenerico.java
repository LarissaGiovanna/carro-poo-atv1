package br.edu.cs.poo.ac.seguro.daos;

import java.io.Serializable;

import br.edu.cesarschool.next.oo.persistenciaobjetos.CadastroObjetos;
import br.edu.cs.poo.ac.seguro.entidades.Registro;

public abstract class DAOGenerico<T extends Registro> {
    private CadastroObjetos cadastro;

    public abstract Class getClasseEntidade();

    public DAOGenerico() {
        cadastro = new CadastroObjetos(getClasseEntidade());
    }

    public Registro buscar(String id) {
        return (Registro) cadastro.buscar(id);
    }

    public boolean incluir(T registro) {
        if (buscar(registro.getIdUnico()) != null) {
            return false;
        }
        cadastro.incluir(registro, registro.getIdUnico());
        return true;
    }

    public boolean alterar(T registro) {
        if (buscar(registro.getIdUnico()) == null) {
            return false;
        }
        cadastro.alterar(registro, registro.getIdUnico());
        return true;
    }

    public boolean excluir(String id) {
        if (buscar(id) == null) {
            return false;
        }
        cadastro.excluir(id);
        return true;
    }

    public Registro[] buscarTodos() {
        Serializable[] objetos = cadastro.buscarTodos();
        if (objetos == null) {
            return new Registro[0];
        }
        Registro[] registros = new Registro[objetos.length];
        for (int i = 0; i < objetos.length; i++) {
            registros[i] = (Registro) objetos[i];
        }
        return registros;
    }
}
