package view;

import controller.ConsultaController;
import controller.MedicoController;
import controller.PacienteController;
import java.util.Scanner;
import model.Medico;
import model.Paciente;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        MedicoController medicoController = new MedicoController();
        PacienteController pacienteController = new PacienteController();
        ConsultaController consultaController = new ConsultaController();

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=== SISTEMA DE CLÍNICA MÉDICA ===");
            System.out.println("1. Cadastrar Médico");
            System.out.println("2. Cadastrar Paciente");
            System.out.println("3. Agendar Consulta");
            System.out.println("4. Listar Informações");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            
            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida! Digite apenas números.");
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.print("Nome do Médico: ");
                    String nomeMedico = scanner.nextLine();
                    System.out.print("Especialização: ");
                    String especializacao = scanner.nextLine();
                    System.out.print("CRM: ");
                    int crm = Integer.parseInt(scanner.nextLine());
                    
                    medicoController.cadastrarMedico(nomeMedico, especializacao, crm);
                    break;

                case 2:
                    System.out.print("Nome do Paciente: ");
                    String nomePaciente = scanner.nextLine();
                    System.out.print("CPF: ");
                    String cpf = scanner.nextLine();
                    
                    pacienteController.cadastrarPaciente(nomePaciente, cpf);
                    break;

                case 3:
                    if (medicoController.getMedicos().isEmpty() || pacienteController.getPacientes().isEmpty()) {
                        System.out.println("Erro: Cadastre pelo menos um médico e um paciente primeiro!");
                        break;
                    }

                    System.out.println("\n--- Selecione o Médico ---");
                    medicoController.listarMedicos();
                    System.out.print("Digite o ID: ");
                    int idMedico = Integer.parseInt(scanner.nextLine());

                    System.out.println("\n--- Selecione o Paciente ---");
                    pacienteController.listarPacientes();
                    System.out.print("Digite o ID: ");
                    int idPaciente = Integer.parseInt(scanner.nextLine());

                    System.out.print("Data e Hora: ");
                    String dataHora = scanner.nextLine();
                    
                    System.out.print("Número do Consultório: ");
                    int consultorio = Integer.parseInt(scanner.nextLine());

                    Medico m = (Medico) medicoController.getMedicos().get(idMedico);
                    Paciente p = (Paciente) pacienteController.getPacientes().get(idPaciente);

                    consultaController.agendarConsulta(dataHora, consultorio, m, p);
                    break;

                case 4:
                    medicoController.listarMedicos();
                    pacienteController.listarPacientes();
                    consultaController.listarConsultas();
                    break;

                case 0:
                    System.out.println("Encerrando o sistema da clínica...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }
        
        scanner.close();
    }
}