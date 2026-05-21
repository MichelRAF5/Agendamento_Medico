package entities;

public class Paciente {
    public String[] cpfPaciente= {"42981530722", "10564278951", "83105426614", "25739160488"};
    public String[] nomePaciente= {"Thiago", "Mariana", "Rodrigo", "Beatriz"};
    public String[] sobrenomesPaciente= {"Silva Medeiros", "Costa Albuquerque", "Alves Fontes", "Souza Guimarães"};
    public int pacienteAtual;

    // Metodo que verifica se o paciente está cadastrado no sistema
    public boolean verificarCadastro(String cpf, String nome, String sobrenomes) {
        boolean temCadastro= false;

        for (int i = 0; i < cpfPaciente.length; i++) {
            if (cpf.equals(cpfPaciente[i]) && nome.equals(nomePaciente[i]) && sobrenomes.equals(sobrenomesPaciente[i])) {
                pacienteAtual= i;
                temCadastro= true;
                break;
            }
        }

        return temCadastro;
    }

}
