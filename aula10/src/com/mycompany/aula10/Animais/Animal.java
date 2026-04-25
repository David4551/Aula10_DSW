package com.mycompany.aula10.Animais;

public class Animal {
    public String especie;
    protected int id;
    int peso; //-- default
    private int patas;

    public Animal (){
        especie = "Cachorro";
        id = 123;
        peso = 17;
        patas = 4;
    }

}
