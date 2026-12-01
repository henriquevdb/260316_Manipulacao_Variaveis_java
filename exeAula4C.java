package exeAula4;

public class exeAula4C {

	static public void main(String[] args) {
		int faturamentoJan = 75000, faturamentoFev = 60000;
		int faturamentoBim = faturamentoJan + faturamentoFev;
		float percEncargos = 0.3f;		
		float encargosBim = faturamentoBim * percEncargos;
		
		System.out.println("faturamento de Janeiro = " +faturamentoJan
				+ "\nfaturamento de fevereiro = " +faturamentoFev
				+ "\nfaturamento bimestre = "+faturamentoBim
				+ "\nporcentagem de encargos = "+percEncargos
				+ "\nencargos bimestre = "+encargosBim);
	}
}
