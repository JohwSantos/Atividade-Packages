/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.etec.sistemacarro.teste;

import br.edu.etec.sistemacarro.model.Carro;

/**
 *
 * @author Admin
 */
public class TesteCarro {
    public static void main(String []args){
        Carro c1 = new Carro("Fiat", "Uno", 1997);
        c1.exibirInfo();
    }
}
