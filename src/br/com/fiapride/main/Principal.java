package br.com.fiapride.main;

import br.com.fiapride.model.Veiculo;

public class Principal {

    public static void main(String[] args) {

        Veiculo veiculo = new Veiculo("Anderson", "XYZ-9876", 20);

        veiculo.adicionarGasolina(150);
        veiculo.consumirGasolina(40);

        System.out.println("Indivíduo: " + veiculo.getIndividuo() +
                " | Placa: " + veiculo.getPlaca() +
                " | Gasolina: " + veiculo.getGasolina());
    }
}