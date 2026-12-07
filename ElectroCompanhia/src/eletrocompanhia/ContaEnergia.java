package eletrocompanhia;

 public class ContaEnergia implements Resumivel, Comparable<ContaEnergia> {
    private static final double TARIFA = 0.92;
    private static final double LIMITE_ISENCAO = 90;
    private static final double CONTRIBUICAO_ILUMINACAO = 0.025;
    private static final double ICMS = 0.22;

    private String mesReferencia;
    private double leituraAnterior;
    private double leituraAtual;

    public ContaEnergia(String mesReferencia, double leituraAnterior, double leituraAtual) {
        if (leituraAtual < leituraAnterior) {
            throw new IllegalArgumentException("A leitura atual nao pode ser menor que a leitura anterior");
        }
        this.mesReferencia = mesReferencia;
        this.leituraAnterior = leituraAnterior;
        this.leituraAtual = leituraAtual;
    }

    public String getMesReferencia() {
        return mesReferencia;
    }

    public double calcularConsumo() {
        return leituraAtual - leituraAnterior;
    }

    public double calcularValorConsumo() {
        return calcularConsumo() * TARIFA;
    }

  
    public double calcularValorTotal() {
        double valorConsumo = calcularValorConsumo();
        if (calcularConsumo() < LIMITE_ISENCAO) {
            return valorConsumo;
        }
        double iluminacao = valorConsumo * CONTRIBUICAO_ILUMINACAO;
        double subtotal = valorConsumo + iluminacao;
        double icms = subtotal * ICMS;
        return subtotal + icms;
    }

    
    public ContaEnergia maisCaraEntre(ContaEnergia outra) {
        if (this.compareTo(outra) >= 0) {
            return this;
        }
        return outra;
    }

    public int compareTo(ContaEnergia outra) {
        return Double.compare(this.calcularValorTotal(), outra.calcularValorTotal());
    }

    public void resumir() {
        System.out.println("Mes: " + mesReferencia
                + " | Consumo: " + calcularConsumo() + " KWh"
                + " | Valor total: R$ " + String.format("%.2f", calcularValorTotal()));
    }
 

}
