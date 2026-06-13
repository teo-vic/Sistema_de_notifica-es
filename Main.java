import java.util.ArrayList;
import java.util.Scanner;

// Interface
interface Notificacao {
    void enviar(String mensagem);
}

// Notificação por E-mail
class NotificacaoEmail implements Notificacao {
    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando e-mail: " + mensagem);
    }
}

// Notificação por SMS
class NotificacaoSms implements Notificacao {
    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando SMS: " + mensagem);
    }
}

// Notificação por WhatsApp
class NotificacaoWhatsApp implements Notificacao {
    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando WhatsApp: " + mensagem);
    }
}

// Classe de Serviço
class ServicoNotificacao {
    public void notificarCliente(Notificacao notificacao, String mensagem) {
        notificacao.enviar(mensagem);
    }
}

// Classe Principal
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Notificacao> notificacoes = new ArrayList<>();
        notificacoes.add(new NotificacaoEmail());      // posição 0
        notificacoes.add(new NotificacaoSms());        // posição 1
        notificacoes.add(new NotificacaoWhatsApp());   // posição 2

        System.out.println("=== Sistema de Notificações ===");
        System.out.println("1 - E-mail 📧");
        System.out.println("2 - SMS 📱");
        System.out.println("3 - WhatsApp 💬");
        System.out.print("Escolha uma opção: ");

        int opcao = scanner.nextInt();
        scanner.nextLine(); // limpa o buffer

        System.out.print("Digite a mensagem: ");
        String mensagem = scanner.nextLine();

        ServicoNotificacao servico = new ServicoNotificacao();

        switch (opcao) {
            case 1:
                servico.notificarCliente(notificacoes.get(0), mensagem);
                break;

            case 2:
                servico.notificarCliente(notificacoes.get(1), mensagem);
                break;

            case 3:
                servico.notificarCliente(notificacoes.get(2), mensagem);
                break;

            default:
                System.out.println("Opção inválida!");
        }

        scanner.close();
    }
}