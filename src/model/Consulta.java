package model;

public class Consulta {

    private String dataHora;
    private int consultorio;
    private Medico medico;
    private Paciente paciente;

    public Consulta(String dataHora, int consultorio, Medico medico, Paciente paciente) {
        this.dataHora = dataHora;
        this.consultorio = consultorio;
        this.medico = medico;
        this.paciente = paciente;
    }

    public String getDataHora(){ 
        return dataHora; 
    }
    public void setDataHora(String dataHora){ 
        this.dataHora = dataHora; 
    }

    public int getConsultorio(){ 
        return consultorio;
    }
    public void setConsultorio(int consultorio){ 
        this.consultorio = consultorio;
    }

    public Medico getMedico(){ 
        return medico;
    }
    public void setMedico(Medico medico){ 
        this.medico = medico;
    }

    public Paciente getPaciente(){ 
        return paciente;
    }
    public void setPaciente(Paciente paciente){ 
        this.paciente = paciente;
    }
}
