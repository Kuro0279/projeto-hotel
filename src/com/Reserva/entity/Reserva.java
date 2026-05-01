package com.Reserva.entity;

public class Reserva {
    private String nomeHospede;
    private int tipoQuarto;
    private int dias;
    private double valorQuarto;
    private double valorTotal;

    public Reserva(String nomeHospede, int tipoQuarto, int dias) {
        this.nomeHospede = nomeHospede;
        this.tipoQuarto = tipoQuarto;
        this.dias = dias;
        this.valorQuarto = tipoQuarto * 15;
        this.valorTotal = valorQuarto * dias;
    }

    //getters


    public String getNomeHospede() {
        return nomeHospede;
    }

    public int getTipoQuarto() {
        return tipoQuarto;
    }

    public int getDias() {
        return dias;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    @Override
    public String toString() {
        return "Reserva:" +
                "\nNome do hóspede: " + nomeHospede +
                "\nDias agendados: " + dias +
                "\nTipo do quarto: " + tipoQuarto +
                "\nValor do quarto: R$" + valorQuarto +
                "\nValor total a ser pago: R$" + valorTotal +
                "\n==================";
    }
}
