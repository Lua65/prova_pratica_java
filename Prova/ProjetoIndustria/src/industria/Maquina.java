package industria;

public class Maquina {
	private String nome;
	private String setor;
	private String status;
	
	
	public String getNome() {
		return nome;
	}
	
	
	public String getSetor() {
		return setor;
	}
	
	public String getStatus() {
		return status;
	}
	
	public void setNome(String nome) {
		if(!nome.trim().isEmpty() && nome != null) {
			this.nome = nome;
		}else {
			System.out.println("Nome inválido!");
		}
	}
	
	
	public void setSetor(String setor) {
		if(!setor.trim().isEmpty() && setor != null) {
			this.setor = setor;
		}else {
			System.out.println("Setor inválido!");
		}
		
		
	}
	
	
	public void setStatus(String status) {
		if(!status.trim().isEmpty() && status != null) {
			this.status = status;
		}else {
			System.out.println("Status inválido!");
		}
		
	}
	
   public void exibirDados() {
	   System.out.println("Nome: " + nome);
	   System.out.println("Setor: " + setor);
	   System.out.println("Status: " + status);
	   
   }
	
	

}
