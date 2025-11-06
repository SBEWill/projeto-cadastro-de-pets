package model;

import java.util.ArrayList;

public class AdicionaALista {
    private ArrayList<Pet> listaGeral;

    public AdicionaALista() {
        this.listaGeral = new ArrayList<>();
    }
public void adicionandoALista(Pet pet){

        listaGeral.add(pet);
}
}
