package controller;

import model.Medico;
import java.util.ArrayList;
import java.util.List;

public class MedicoController {
    private List<Medico> medicos;

    public MedicoController() {
        this.medicos = new ArrayList<>();
    }

    public void cadastrarMedico(String nome, String especializacao, int crm) {
        Medico novoMedico = new Medico(nome, especializacao, crm);
        medicos.add(novoMedico);
        System.out.println("Médico(a) " + nome + " cadastrado com sucesso!");
    }

    public List<Medico> getMedicos() {
        return medicos;
    }

    public void listarMedicos() {
        System.out.println("\n--- LISTA DE MÉDICOS ---");
        if (medicos.isEmpty()) {
            System.out.println("Nenhum médico cadastrado.");
        } else {
            for (int i = 0; i < medicos.size(); i++) {
                System.out.println("[" + i + "] " + medicos.get(i).getNome() + " - CRM: " + medicos.get(i).getCrm());
            }
        }
    }
}