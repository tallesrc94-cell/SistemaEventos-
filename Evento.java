import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Evento {
    private String nome;
    private String endereco;
    private String categoria;
    private LocalDateTime horario;
    private String descricao;
    private ArrayList<Usuario> participantes; // lista de participantes

    public Evento(String nome, String endereco, String categoria, LocalDateTime horario, String descricao) {
        this.nome = nome;
        this.endereco = endereco;
        this.categoria = categoria;
        this.horario = horario;
        this.descricao = descricao;
        this.participantes = new ArrayList<>(); // inicializa a lista
    }

    public String getNome() {
        return nome;
    }

    // método para adicionar participantes
    public void adicionarParticipante(Usuario usuario) {
        participantes.add(usuario);
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return "Evento: " + nome +
               ", Endereço: " + endereco +
               ", Categoria: " + categoria +
               ", Horário: " + horario.format(formatter) +
               ", Descrição: " + descricao +
               ", Participantes: " + participantes.size();
    }
}