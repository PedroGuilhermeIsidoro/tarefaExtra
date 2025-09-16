package tarefaextra;
import java.util.ArrayList;
import java.util.List;

public class TarefaExtra {

    public static void main(String[] args) {

        List<ContaSalario> funcionarios = new ArrayList<>();
        
        funcionarios.add(new ContaSalario("João J.", "TI", 4500.00));
        funcionarios.add(new ContaSalario("Josias J.", "RH", 3800.00));
        funcionarios.add(new ContaSalario("Jonathan J.", "Vendas", 5200.00));
        funcionarios.add(new ContaSalario("José J.", "TI", 4800.00));
        funcionarios.add(new ContaSalario("Joaquim J.", "RH", 5500.00));
        funcionarios.add(new ContaSalario("Joca J.", "Vendas", 4000.00));
        funcionarios.add(new ContaSalario("Jon J.", "TI", 4900.00));
        funcionarios.add(new ContaSalario("John J.", "RH", 4600.00));
        funcionarios.add(new ContaSalario("Jhohn J.", "Vendas", 5800.00));
        funcionarios.add(new ContaSalario("Jesus J.", "TI", 5100.00));
        funcionarios.add(new ContaSalario("Jo J.", "RH", 3900.00));
        funcionarios.add(new ContaSalario("Jeca J.", "Vendas", 4700.00));
        funcionarios.add(new ContaSalario("Jaqueline J.", "TI", 5600.00));
        funcionarios.add(new ContaSalario("Joana J.", "RH", 5000.00));
        funcionarios.add(new ContaSalario("Joaquina J.", "Vendas", 4900.00));

  double somaTI = 0;
        int countTI = 0;
        
        double somaRH = 0;
        int countRH = 0;
        
        double somaVendas = 0;
        int countVendas = 0;
        
        double somaTotal = 0;

        //Soma
        for (ContaSalario conta : funcionarios) {
            String setor = conta.getSetor();
            double salario = conta.getSalario();
            
            somaTotal += salario;
            
            if (setor.equals("TI")) {
                somaTI += salario;
                countTI++;
            } else if (setor.equals("RH")) {
                somaRH += salario;
                countRH++;
            } else if (setor.equals("Vendas")) {
                somaVendas += salario;
                countVendas++;
            }
        }

        double mediaTI = somaTI / countTI;
        double mediaRH = somaRH / countRH;
        double mediaVendas = somaVendas / countVendas;

        System.out.println("SOMA POR SETOR:");
        System.out.println("TI: R$ " + somaTI + " - Media: R$ " + mediaTI + " - Funcionarios: " + countTI);
        System.out.println("RH: R$ " + somaRH + " - Media: R$ " + mediaRH + " - Funcionarios: " + countRH);
        System.out.println("Vendas: R$ " + somaVendas + " - Media: R$ " + mediaVendas + " - Funcionarios: " + countVendas);
        System.out.println();
        System.out.println("SOMA TOTAL: R$" + somaTotal);
    }
}