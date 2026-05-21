package entities;

public class Medico {
    public String[] nomeMedico= {"Ana Beatriz Fontes", "Carlos Eduardo Moreira", "Gabriela Neves Toledo"};
    public String[] especialidadeMedico= {"Cardiologia", "Ortopedia", "Dermatologia"};
    public String[] horarioMedico= {"08:00", "09:30", "11:00"};
    // Matriz de disponiilidades, cada linha corresponde a um medico e cada colna a um horario ( disponibilidadeMedico[indiceLinha][indiceColuna] ):
    public boolean[][] disponibilidadeMedico= {
            {true, false, true}, // Disponibilidade da Cardiologista Ana Beatriz Fontes (indice 0)
            {false, true, true}, // Disponibilidade do Ortopedista Carlos Eduardo Moreira (indice 1)
            {true, true, true}  // Disponibilidade da Dermatologista Gabriela Neves Toledo (indice 2)
    };
    public int medicoAtual;

    // Metodo de verificação de existencia da especialidade desejada pelo paciente:
    public boolean verificarEspecialidade(String especializacao) {
        boolean temEspecialidade= false;

        for (int i = 0; i < especialidadeMedico.length; i++) {
            if(especializacao.equals(especialidadeMedico[i])) {
                medicoAtual= i;
                temEspecialidade= true;
                break;
            }
        }

        return temEspecialidade;
    }

    // Metodo de exibição do médico e dos horarios disponíveis para o mesmo:
    public String exibirHorarios() {
        String dadosMedico=
                "Nome do(a) profissional: "+nomeMedico[medicoAtual]+
                        "\nEspecialidade: "+especialidadeMedico[medicoAtual]+
                        "\nHorários disponíveis: \n";

        String horariosDisponiveis= "";

        for (int i = 0; i < horarioMedico.length; i++) {
            if (disponibilidadeMedico[medicoAtual][i]) {
                horariosDisponiveis+= String.format(i+1+"- "+horarioMedico[i]+"\n");
            }
        }

        if (horariosDisponiveis.equals("")) {
            horariosDisponiveis= "Não há horarios disponíveis para este médico";
        }

        return dadosMedico + horariosDisponiveis;
    }

    // Metodo para marcar consultas e alterar a disponibilidade na matriz 'disponibilidadeMedico':
    public String agendarConsulta(int indiceHorario) {
        if (disponibilidadeMedico[medicoAtual][indiceHorario]) {
            disponibilidadeMedico[medicoAtual][indiceHorario]= false;
            return String.format(
                    "========================================="+
                            "\nConsulta agendada:"+
                            "\nNome do profissional: "+nomeMedico[medicoAtual]+
                            "\nEspecialidade: "+especialidadeMedico[medicoAtual]+
                            "\nHorário: "+horarioMedico[indiceHorario]
            );
        }
        else
            return "Não foi possível agendar sua consulta";
    }
}
