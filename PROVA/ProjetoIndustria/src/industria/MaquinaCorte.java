package industria;

public class MaquinaCorte extends Maquina {
	private String tipoCorte;

	public String getTipoCorte() {
		return tipoCorte;
	}

	public void setTipoCorte(String tipoCorte) {
		if (tipoCorte != null && !tipoCorte.trim().isBlank()) {
			this.tipoCorte = tipoCorte;
		} else {
			System.out.println("Tipo de corte está invalido!!");
		}
	}

	@Override
	public void exibirDados() {
		super.exibirDados();
		System.out.println("Seu tipo de corte: " + getTipoCorte());
	}
}
