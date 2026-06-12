package industria;

public class App {

	public static void main(String[] args) {
	 MaquinaCorte maquinaCorte1 = new MaquinaCorte();
	 
	 maquinaCorte1.setNome("Cortadora CNC 01");
	 maquinaCorte1.setSetor("Corte");
	 maquinaCorte1.setStatus("Em operação");
	 maquinaCorte1.setTipoCorte("Laser");
	 
	 maquinaCorte1.getNome();
	 maquinaCorte1.getSetor();
	 maquinaCorte1.getStatus();
	 maquinaCorte1.getTipoCorte();
	 maquinaCorte1.exibirDados();
	 
	 System.out.println();
	 
	 MaquinaSolda maquinaSolda1 = new MaquinaSolda();
	 
	 maquinaSolda1.setNome("Soldadora MIG 02");
	 maquinaSolda1.setSetor("Soldagem");
	 maquinaSolda1.setStatus("Disponivel");
	 maquinaSolda1.setTipoSolda("MIG");
	 
	 maquinaSolda1.getNome();
	 maquinaSolda1.getSetor();
	 maquinaSolda1.getStatus();
	 maquinaSolda1.getTipoSolda();
	 maquinaSolda1.exibirDados();
	

	}

}
