package AV3;
public class Main {
    public static void main(String[] args) {
        HospitalSistema hospital = new HospitalSistema();       
        System.out.println("--- CHEGADA ---");
        hospital.chegarNaRecepcao("João Silva"); 
        hospital.chegarNaRecepcao("Maria Souza"); 
        hospital.chegarNaRecepcao("Pedro Santos"); 
        System.out.println("\n--- CLASSIFICAÇÃO DE RISCO ---");
        hospital.realizarTriagem(1); 
        hospital.realizarTriagem(5);
        hospital.realizarTriagem(3);
        hospital.mostrarFilas();
        System.out.println("\n--- ATENDIMENTO MÉDICO ---");
        hospital.realizarAtendimento("ECG realizado e medicação venosa aplicada");
        hospital.realizarAtendimento("Prescrição de antitérmico e repouso");
        hospital.mostrarHistorico();
    }
}