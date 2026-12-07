package eletrocompanhia;
  

import java.util.ArrayList;
import java.util.List;

public class Imovel {
    private static final int MAX_CONTAS = 12;

    private int codigoRegistro;
    private List<ContaEnergia> contas;

    public Imovel(int codigoRegistro) {
        this.codigoRegistro = codigoRegistro;
        this.contas = new ArrayList<ContaEnergia>();
    }

    public int getCodigoRegistro() {
        return codigoRegistro;
    }

    
    public void adicionarConta(ContaEnergia conta) {
        if (contas.size() == MAX_CONTAS) {
            contas.remove(0);
        }
        contas.add(conta);
    }

    public double calcularMedia() {
        if (contas.isEmpty()) {
            return 0;
        }
        double soma = 0;
        for (ContaEnergia c : contas) {
            soma += c.calcularValorTotal();
        }
        return soma / contas.size();
    }

    public ContaEnergia buscarContaMaisCara() {
        if (contas.isEmpty()) {
            return null;
        }
        ContaEnergia maisCara = contas.get(0);
        for (ContaEnergia c : contas) {
            maisCara = maisCara.maisCaraEntre(c);
        }
        return maisCara;
    }

    
    public void resumirContasAcimaDaMedia() {
        double media = calcularMedia();
        System.out.println("Contas acima da media (R$ " + String.format("%.2f", media) + ") - Imovel " + codigoRegistro);
        for (ContaEnergia c : contas) {
            if (c.calcularValorTotal() > media) {
                c.resumir();
            }
        }
    }

    
    public void resumoAnual() {
        System.out.println("Resumo anual - Imovel " + codigoRegistro);
        for (ContaEnergia c : contas) {
            c.resumir();
        }
    }
}

