package controller;

import java.util.ArrayList;
import java.util.List;
import model.Paciente;

public class PacienteController {
    private List<Paciente> pacientes;

    public PacienteController() {
        this.pacientes = new ArrayList<>();
    }

    public void cadastrarPaciente(String nome, String cpf) {
        Paciente novoPaciente = new Paciente(nome, cpf);
        pacientes.add(novoPaciente);
        System.out.println("Paciente " + nome + " cadastrado com sucesso!");
    }

    public List<Paciente> getPacientes() {
        return pacientes;
    }

    public void listarPacientes() {
        System.out.println("\n--- LISTA DE PACIENTES ---");
        if (pacientes.isEmpty()) {
            System.out.println("Nenhum paciente cadastrado.");
        } else {
            for (int i = 0; i < pacientes.size(); i++) {
                System.out.println("[" + i + "] " + pacientes.get(i).getNome() + " - CPF: " + pacientes.get(i).getCpf());
            }
        }
    }
}