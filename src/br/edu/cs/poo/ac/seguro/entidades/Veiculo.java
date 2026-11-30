package br.edu.cs.poo.ac.seguro.entidades;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
public class Veiculo implements Registro {
    private static final long serialVersionUID = 1L;
    @Getter @Setter
    private String placa;
    @Getter @Setter
    private int ano;
    @Getter @Setter
    private Segurado proprietario;
    @Getter @Setter
    private CategoriaVeiculo categoria;

    public String getIdUnico(){
        return getPlaca();
    }
}