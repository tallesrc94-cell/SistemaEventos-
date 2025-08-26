import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {
    private static ArrayList<Usuario> usuarios = new ArrayList<>();
    private static ArrayList<Evento> eventos = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n=== Sistema de Eventos ===");
            System.out.println("1. Cadastrar Usuário");
            System.out.println("2. Cadastrar Evento");
            System.out.println("3. Listar Usuários");
            System.out.println("4. Listar Eventos");
            System.out.println("5. Participar de evento"); // ✅ corrigido (faltava ;)
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {
                case 1 -> cadastrarUsuario();
                case 2 -> cadastrarEvento();
                case 3 -> listarUsuarios();
                case 4 -> listarEventos();
                case 5 -> participarDeEvento(); // ✅ corrigido (sem espaço no nome)
                case 0 -> System.out.println("Encerrando o sistema...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    // === MÉTODOS DO MENU ===

    private static void cadastrarUsuario() {
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Cidade: ");
        String cidade = sc.nextLine();

        Usuario usuario = new Usuario(nome, email, cidade);
        usuarios.add(usuario);

        System.out.println("Usuário cadastrado com sucesso!");
    }

    private static void cadastrarEvento() {
        System.out.print("Nome do evento: ");
        String nome = sc.nextLine();
        System.out.print("Endereço: ");
        String endereco = sc.nextLine();
        System.out.print("Categoria: ");
        String categoria = sc.nextLine();
        System.out.print("Horário (dd/MM/yyyy HH:mm): ");
        String horarioStr = sc.nextLine();
        LocalDateTime horario = LocalDateTime.parse(horarioStr, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        System.out.print("Descrição: ");
        String descricao = sc.nextLine();

        Evento evento = new Evento(nome, endereco, categoria, horario, descricao);
        eventos.add(evento);

        System.out.println("Evento cadastrado com sucesso!");
    }

    private static void listarUsuarios() {
        System.out.println("\n=== Usuários cadastrados ===");
        for (Usuario u : usuarios) {
            System.out.println(u);
        }
    }

    private static void listarEventos() {
        System.out.println("\n=== Eventos cadastrados ===");
        for (Evento e : eventos) {
            System.out.println(e);
        }
    }

    private static void participarDeEvento() {
        if (usuarios.isEmpty() || eventos.isEmpty()) {
            System.out.println("É necessário ter usuários e eventos cadastrados antes.");
            return;
        }

        System.out.println("\n=== Usuários ===");
        for (int i = 0; i < usuarios.size(); i++) {
            System.out.println(i + " - " + usuarios.get(i).getNome());
        }
        System.out.print("Escolha o número do usuário: ");
        int usuarioIndex = sc.nextInt();
        sc.nextLine();
        if (usuarioIndex < 0 || usuarioIndex >= usuarios.size()) {
            System.out.println("Usuário inválido.");
            return;
        }

        System.out.println("\n=== Eventos ===");
        for (int i = 0; i < eventos.size(); i++) {
            System.out.println(i + " - " + eventos.get(i).getNome());
        }
        System.out.print("Escolha o número do evento: ");
        int eventoIndex = sc.nextInt();
        sc.nextLine();
        if (eventoIndex < 0 || eventoIndex >= eventos.size()) {
            System.out.println("Evento inválido.");
            return;
        }

        Usuario usuario = usuarios.get(usuarioIndex);
        Evento evento = eventos.get(eventoIndex);

        evento.adicionarParticipante(usuario);
        System.out.println(usuario.getNome() + " agora está participando do evento " + evento.getNome());
    }
}