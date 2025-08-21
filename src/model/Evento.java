package model;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.time.*;

public class Evento {
	// Atributos
	private String nome;
	private String descricao;
	private LocalDate data;
	private int capacidadeMaxima;
	private HashSet<Participante> inscritos;

	// Construtor
	public Evento(String nome, String descricao, LocalDate data, int capacidadeMaxima) {
		this.nome = nome;
		this.descricao = descricao;
		this.data = data;
		this.capacidadeMaxima = capacidadeMaxima;
		this.inscritos = new HashSet<>();
	}

	// Getters e Setters
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public LocalDate getData() {
		return data;
	}

	public void setData(LocalDate data) {
		this.data = data;
	}

	public int getCapacidadeMaxima() {
		return capacidadeMaxima;
	}

	public void setCapacidadeMaxima(int capacidadeMaxima) {
		this.capacidadeMaxima = capacidadeMaxima;
	}

	// Métodos

	public boolean adicionarParticipante(Participante p) {
		//TODO Criar o metodo para adicionar participantes

		return false;
	}

	public boolean removerParticipante(Participante p) {
		if(inscritos.isEmpty()) {
			
		}else {
			
		}
		return false;
	}

	public void marcarPresenca(Participante p) {
		// TODO marcar presença no evento
	}

	public int getTotalInscritos() {
		return inscritos.size();
	}

	@Override
	public String toString() {
		return "Evento: " + nome + " | Data: " + data + " | Capacidade: " + capacidadeMaxima + " | Inscritos: "
				+ inscritos.size();
	}

}
