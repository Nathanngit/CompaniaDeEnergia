package eletrocompanhia;

public class APP {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Imovel imovel = new Imovel(1011);

        imovel.adicionarConta(new ContaEnergia("Jan/2026", 1000, 1120));
        imovel.adicionarConta(new ContaEnergia("Fev/2026", 1120, 1235));
        imovel.adicionarConta(new ContaEnergia("Mar/2026", 1235, 1310));
        imovel.adicionarConta(new ContaEnergia("Abr/2026", 1310, 1400));
        imovel.adicionarConta(new ContaEnergia("Mai/2026", 1400, 1490));
        imovel.adicionarConta(new ContaEnergia("Jun/2026", 1490, 1640));
        imovel.adicionarConta(new ContaEnergia("Jul/2026", 1640, 1790));
        imovel.adicionarConta(new ContaEnergia("Ago/2026", 1790, 1900));
        imovel.adicionarConta(new ContaEnergia("Set/2026", 1900, 2050));
        imovel.adicionarConta(new ContaEnergia("Out/2026", 2050, 2210));
        imovel.adicionarConta(new ContaEnergia("Nov/2026", 2210, 2330));
        imovel.adicionarConta(new ContaEnergia("Dez/2026", 2330, 2500));

        imovel.resumoAnual();
        System.out.println();

        System.out.println("Valor medio das contas: R$ " + String.format("%.2f", imovel.calcularMedia()));
        System.out.println("Conta mais cara:");
        imovel.buscarContaMaisCara().resumir();
        System.out.println();

        imovel.resumirContasAcimaDaMedia();
        System.out.println();

        
        ContaEnergia a = new ContaEnergia("Jan/2026", 1000, 1120);
        ContaEnergia b = new ContaEnergia("Fev/2026", 1120, 1235);
        System.out.println("Comparacao entre duas contas - a mais cara foi:");
        a.maisCaraEntre(b).resumir();
		
		
	}

}
