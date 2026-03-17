package br.com.fiapride.model;

public class Veiculo {

    private String individuo;
    private String placa;
    private double gasolina;

    public Veiculo(String individuo, String placa, double gasolina) {
        this.individuo = individuo;
        this.placa = placa;
        definirGasolina(gasolina);
    }

    public String getIndividuo() {
        return individuo;
    }

    public String getPlaca() {
        return placa;
    }

    public double getGasolina() {
        return gasolina;
    }

    public void definirGasolina(double gasolina) {
        if (gasolina >= 0) {
            this.gasolina = gasolina;
        } else {
            System.out.println("Erro: a gasolina não pode ser negativa.");
            this.gasolina = 0;
        }
    }

    public void adicionarGasolina(double quantidade) {
        if (quantidade > 0) {
            gasolina += quantidade;
        } else {
            System.out.println("Erro: valor inválido para abastecimento.");
        }
    }

    public void consumirGasolina(double quantidade) {
        if (quantidade <= 0) {
            System.out.println("Erro: valor inválido para consumo.");
            return;
        }

        if (gasolina >= quantidade) {
            gasolina -= quantidade;
        } else {
            System.out.println("Erro: gasolina insuficiente.");
        }
    }
}