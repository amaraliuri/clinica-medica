package controller;

import java.util.ArrayList;
import java.util.List;
import model.Consulta;
import model.Medico;
import model.Paciente;

public class ConsultaController {
    private List<Consulta> consultas;

    public ConsultaController() {
        this.consultas = new ArrayList<>();
    }

    public void agendarConsulta(String dataHora, int consultorio, Medico medico, Paciente paciente) {
        Consulta novaConsulta = new Consulta(dataHora, consultorio, medico, paciente);
        consultas.add(novaConsulta);
        System.out.println("Consulta agendada com sucesso para " + dataHora + "!");
    }

    public void listarConsultas() {
        System.out.println("\n--- CONSULTAS AGENDADAS ---");
        if (consultas.isEmpty()) {
            System.out.println("Nenhuma consulta agendada.");
        } else {
            for (Consulta c : consultas) {
                System.out.println("Data: " + c.getDataHora() + " | Sala: " + c.getConsultorio());
                System.out.println("   Médico(a): " + c.getMedico().getNome());
                System.out.println("   Paciente: " + c.getPaciente().getNome());
                System.out.println("---------------------------------");
            }
        }
    }
}