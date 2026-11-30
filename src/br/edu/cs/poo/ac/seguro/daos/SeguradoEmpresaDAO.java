package br.edu.cs.poo.ac.seguro.daos;

import br.edu.cesarschool.next.oo.persistenciaobjetos.CadastroObjetos;
import br.edu.cs.poo.ac.seguro.entidades.SeguradoEmpresa;

public class SeguradoEmpresaDAO extends SeguradoDAO{

    public SeguradoEmpresaDAO() {
        cadastro = new CadastroObjetos(SeguradoEmpresa.class);
    }
    public SeguradoEmpresa buscar(String numero){
        return (SeguradoEmpresa) super.buscar(numero);
    }
    public boolean incluir(SeguradoEmpresa segurado) {
        if (buscar(segurado.getCnpj()) != null) {
            return false;
        } else {
            cadastro.incluir(segurado, segurado.getCnpj());
            return true;
        }
    }
    public boolean alterar(SeguradoEmpresa segurado) {
        if (buscar(segurado.getCnpj()) == null) {
            return false;
        } else {
            cadastro.alterar(segurado, segurado.getCnpj());
            return true;
        }
    }
    public boolean excluir(String numero) {
        if (buscar(numero) == null) {
            return false;
        } else {
            cadastro.excluir(numero);
            return true;
        }
    }

    @Override
    public Class getClasseEntidade() {
        return SeguradoEmpresa.class;
    }
}

