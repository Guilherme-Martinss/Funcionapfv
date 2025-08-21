package model;

public class Participante {
	// Atributos
	private String nome;
	private String email;
	private String telefone;
	private boolean presente; // se for true = presente, se for false = ausente

	// Construtor
	public Participante(String nome, String email, String telefone) {
		this.setNome(nome);
		this.setEmail(email);
		this.setTelefone(telefone);
		this.setPresente(false); // Falso como padrão,até definir se está ausente ou presente
	}

	// Getters e Setters
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public boolean isPresente() {
		return presente;
	}

	public void setPresente(boolean presente) {
		this.presente = presente;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	// Métodos
	public void confirmaPresenca() {
		this.presente = true;
	}

	public void cancelaPresenca() {
		this.presente = false;
	}

	@Override
	public String toString() {

		return "Participante: " + nome + " | Email: " + email + " | Telefone: " + telefone + " | Presença: "
				+ (presente ? "Presente" : "Ausente");
	}

	// Para HashSet não aceitar duplicados com base no email
	@Override
	public int hashCode() {
		return email.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof Participante))
			return false;
		Participante outro = (Participante) obj;
		return this.email.equalsIgnoreCase(outro.email);
	}

}
