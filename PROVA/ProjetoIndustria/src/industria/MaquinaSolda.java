package industria;

public class MaquinaSolda extends Maquina {
	private String tipoSolda;

	public String getTipoSolda() {
		return tipoSolda;
	}

	public void setTipoSolda(String tipoSolda) {
		if (tipoSolda != null && !tipoSolda.trim().isBlank()) {
			this.tipoSolda = tipoSolda;
		} else {
			System.out.println("Tipo de solda invalido!!");
		}
	}

	@Override
	public void exibirDados() {
		super.exibirDados();
		System.out.println("Seu tipo de soldagem: " + getTipoSolda());
	}

}
