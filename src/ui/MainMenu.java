package ui;

import model.Evento;
import model.Participante;
import service.EventoService;
import exceptions.EventoLotadoException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class MainMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EventoService service = new EventoService();
        ArrayList<Evento> eventos = new ArrayList<>();

        Evento e1 = new Evento("Workshop Java", LocalDate.now().plusDays(5), 2);
        eventos.add(e1);

        try {
            service.inscreverParticipante(e1, new Participante("Ana", "ana@email.com"));
            service.inscreverParticipante(e1, new Participante("João", "joao@email.com"));
            service.inscreverParticipante(e1, new Participante("Maria", "maria@email.com")); // vai dar erro
        } catch (EventoLotadoException ex) {
            System.out.println(ex.getMessage());
        }

        System.out.println("Participantes do evento:");
        for (Participante p : e1.getParticipantes()) {
            System.out.println("- " + p.getNome());
        }
    }
}