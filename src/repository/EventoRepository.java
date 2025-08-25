package repository;

import model.Evento;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class EventoRepository {
    private String arquivo = "eventos.csv";

    public void salvarEventos(ArrayList<Evento> eventos) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(arquivo));
        for (Evento e : eventos) {
            bw.write(e.getNome() + ";" + e.getData() + ";" + e.getCapacidadeMaxima());
            bw.newLine();
        }
        bw.close();
    }

    public ArrayList<Evento> carregarEventos() throws IOException {
        ArrayList<Evento> eventos = new ArrayList<>();
        File f = new File(arquivo);
        if (!f.exists()) return eventos;

        BufferedReader br = new BufferedReader(new FileReader(f));
        String linha;
        while ((linha = br.readLine()) != null) {
            String[] partes = linha.split(";");
            Evento e = new Evento(
                partes[0],
                linha, LocalDate.parse(partes[1]),
                Integer.parseInt(partes[2])
            );
            eventos.add(e);
        }
        br.close();
        return eventos;
    }
}