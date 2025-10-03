import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String horario, nomeDestino;
        double tarifa, desconto, valorFinal;
        int destino, idade;

        Scanner sc = new Scanner(System.in);

        System.out.print("""
                ===============================================================
                          Digite o número referente ao destino escolhido:
                ===============================================================
                Id| Destino          |Tarifa base | Horários
                ===============================================================
                1 | Florianópolis    | R$75,00    | 08:00, 14:00, 18;00
                2 | Porto Alegre     | R$120,00   | 07:30, 13:30, 20:00
                3 | Curitiba         | R$150,00   | 06:00, 12:00, 22:00
                4 | São Paulo        | R$180,00   | 05:00, 11:00, 17:00, 23:00
                5 | Rio de Janeiro   | R$220,00   | 06:30, 13:00, 19,00
                6 | Belo Horizonte   | R$200,00   | 09:00, 15:00, 21:00
                ===============================================================
                """);

        destino = sc.nextInt();

        System.out.print("""
                ===============================================================
                                Digite a idade do passageiro:
                ===============================================================
                """);

        idade = sc.nextInt();
        sc.nextLine();

        switch (destino) {
            case 1:
                nomeDestino = "Florianópolis";
                tarifa = 75.00;
                System.out.print("""
                        ==============================================================
                        1 | Florianópolis    | R$75,00    | 08:00, 14:00, 18:00
                        ==============================================================
                                          Digite o horário desejado:
                        ==============================================================
                        """);

                horario = sc.nextLine();

                if (!horario.equals("08:00") && !horario.equals("14:00") && !horario.equals("18:00")) {
                    System.out.print("Horário não disponível\n");

                } else {
                    System.out.print("Horário disponível\n");
                }
                break;
            case 2:
                nomeDestino = "Porto Alegre";
                tarifa = 120.00;
                System.out.print("""
                        ==============================================================
                        2 | Porto Alegre     | R$120,00   | 07:30, 13:30, 20:00
                        ==============================================================
                          Digite o horário desejado:
                        ==============================================================
                        """);

                horario = sc.nextLine();

                if (!horario.equals("07:30") && !horario.equals("13:30") && !horario.equals("20:00")) {
                    System.out.print("Horário não disponível\n");

                } else {
                    System.out.print("Horário disponível\n");
                }
                break;

            case 3:
                nomeDestino = "Curitiba";
                tarifa = 150.00;
                System.out.print("""
                        ==============================================================
                        3 | Curitiba         | R$150,00   | 06:00, 12:00, 22:00
                        ==============================================================
                                          Digite o horário desejado:
                        ==============================================================
                        """);

                horario = sc.nextLine();

                if (!horario.equals("06:00") && !horario.equals("12:00") && !horario.equals("22:00")) {
                    System.out.print("Horário não disponível");

                } else {
                    System.out.print("Horário disponível\n");
                }
                break;

            case 4:
                nomeDestino = "São Paulo";
                tarifa = 180.00;

                System.out.print("""
                        ==============================================================
                        4 | São Paulo        | R$180,00   | 05:00, 11:00, 17:00, 23:00
                        ==============================================================
                                          Digite o horário desejado:
                        ==============================================================
                        """);

                horario = sc.nextLine();

                if (!horario.equals("05:00") && !horario.equals("11:00") && !horario.equals("17:00")
                        && !horario.equals("23:00")) {
                    System.out.print("Horário não disponível\n");

                } else {
                    System.out.print("Horário disponível");
                }
                break;

            case 5:
                nomeDestino = "Rio de Janeiro";
                tarifa = 220.00;

                System.out.print("""
                        ==============================================================
                        5 | Rio de Janeiro   | R$220,00   | 06:30, 13:00, 19:00
                        ==============================================================
                                         Digite o horário desejado:
                        ==============================================================
                        """);

                horario = sc.nextLine();

                if (!horario.equals("06:30") && !horario.equals("13:00") && !horario.equals("19:00")) {
                    System.out.print("Horário não disponível\n");

                } else {
                    System.out.print("Horário disponível\n");
                }
                break;

            case 6:
                nomeDestino = "Belo Horizonte";
                tarifa = 200.00;
                System.out.print("""
                        ==============================================================
                        6 | Belo Horizonte   | R$200,00   | 09:00, 15:00, 21:00
                        ==============================================================
                                          Digite o horário desejado:
                        ==============================================================
                        """);

                horario = sc.nextLine();

                if (!horario.equals("09:00") && !horario.equals("15:00") && !horario.equals("21:00")) {
                    System.out.print("Horário não disponível\n");

                } else {
                    System.out.print("Horário disponível\n");
                }
                break;

            default:
                System.out.println("Digite um código válido");
                return;
        }


        if (idade >= 18 && idade <= 59) {
            desconto = 0.0;
            System.out.println("Desconto = 0%");

        } else if (idade >= 60) {
            desconto = 0.7;
            System.out.println("Desconto = 30%");

        } else if (idade >= 6 && idade <= 17) {
            desconto = 0.5;
            System.out.println("Desconto = 50%");

        } else {
            desconto = 1;
            System.out.println("Desconto = 100%");
        }

        valorFinal = tarifa - (tarifa * desconto);

        System.out.printf("""
                \n
                ==Bilhete rodoviário=======================
                
                Destino: %s                  Horário: %s
                
                Idade: %d anos
                
                Desconto: %.0f%%
                
                Valor Final: R$%.2f
                
                ===========================================
                """, nomeDestino, horario, idade, desconto * 100, valorFinal);

        sc.close();
    }
}
