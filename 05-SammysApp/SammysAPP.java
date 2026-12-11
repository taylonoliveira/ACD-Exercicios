import java.util.Scanner;
public class SammysAPP {
    public void executar() {
        // O menu usa a interface, sem precisar saber como a lista funciona por dentro.
        Rentables rentals = new Rentals();
        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.println("1 - Confirmar aluguel | 2 - Listar aluguéis | 0 - Sair");
                if (!sc.hasNextLine()) break;
                try {
                    int op = Integer.parseInt(sc.nextLine());
                    if (op == 0) break;
                    if (op == 2) { System.out.println(rentals.listAll()); continue; }
                    if (op != 1) { System.out.println("Opção inválida"); continue; }
                    for (EquipmentAndValues e : EquipmentAndValues.values())
                        System.out.printf("%d - %s | taxa $%.2f | hora $%.2f%n", e.ordinal()+1, e.getDescription(), e.getBasicTax(), e.getTaxPerHour());
                    System.out.print("Equipamento: "); int id = Integer.parseInt(sc.nextLine());
                    if (id < 1 || id > 8) throw new InvalidEquipmentException(id, "menu");
                    System.out.print("Tempo em minutos: "); int tempo = Integer.parseInt(sc.nextLine());
                    boolean aula = false;
                    if (id <= 5) {
                        System.out.print("Incluir aula (s/n)? "); String resposta = sc.nextLine();
                        if (!resposta.equalsIgnoreCase("s") && !resposta.equalsIgnoreCase("n")) throw new IllegalArgumentException("Responda s ou n");
                        aula = resposta.equalsIgnoreCase("s");
                    }
                    System.out.println(rentals.newRental(id, tempo, aula));
                } catch (NumberFormatException e) { System.out.println("Digite um número inteiro."); }
                catch (InvalidEquipmentException | IllegalArgumentException e) { System.out.println(e.getMessage()); }
            }
        }
    }
}
