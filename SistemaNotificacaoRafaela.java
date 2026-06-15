import java.util.Scanner;

interface Notificacao {
    void enviar(String mensagem);
}

class NotificacaoEmail implements Notificacao {
    public void enviar(String mensagem) {
        System.out.println("Enviando e-mail: " + mensagem);
    }
}

class NotificacaoSms implements Notificacao {
    public void enviar(String mensagem) {
        System.out.println("Enviando SMS: " + mensagem);
    }
}

class NotificacaoWhatsApp implements Notificacao {
    public void enviar(String mensagem) {
        System.out.println("Enviando WhatsApp: " + mensagem);
    }
}

class ServicoNotificacao {
    public void notificar(Notificacao notificacao, String mensagem) {
        notificacao.enviar(mensagem);
    }
}

class FabricaNotificacao {
    public static Notificacao criar(int tipo) {
        return switch (tipo) {
            case 1 -> new NotificacaoEmail();
            case 2 -> new NotificacaoSms();
            case 3 -> new NotificacaoWhatsApp();
            default -> null;
        };
    }
}

class Menu {
    private Scanner scanner = new Scanner(System.in);

    public int escolherTipo() {
        System.out.println("1 - E-mail");
        System.out.println("2 - SMS");
        System.out.println("3 - WhatsApp");
        System.out.print("Opção: ");
        return scanner.nextInt();
    }

    public String digitarMensagem() {
        scanner.nextLine(); // limpar buffer
        System.out.print("Mensagem: ");
        return scanner.nextLine();
    }
}

public class Main {
    public static void main(String[] args) {
        Menu menu = new Menu();
        ServicoNotificacao servico = new ServicoNotificacao();

        int tipo = menu.escolherTipo();
        String mensagem = menu.digitarMensagem();

        Notificacao notificacao = FabricaNotificacao.criar(tipo);

        if (notificacao == null) {
            System.out.println("Opção inválida!");
            return;
        }

        servico.notificar(notificacao, mensagem);
    }
}