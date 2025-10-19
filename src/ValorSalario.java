import java.util.Scanner;

public class ValorSalario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("informe seu salario bruto");
        double salarioBruto = sc.nextDouble();

        final double HORAS_MES = 220.0;

        double inss;
        if (salarioBruto <= 1412.00){
            inss = salarioBruto * 0.075;
        } else if (salarioBruto <= 2666.68) {
            inss = (1412.00 * 0.075) + ((salarioBruto - 1412) * 0.09);
        } else if (salarioBruto <= 4000.03) {
            inss = (1412.00 * 0.075) + ((2666.68 - 1412.00) * 0.09) + ((salarioBruto - 2666.68) * 0.12);
        } else if (salarioBruto >= 7786.02) {
            inss = ( 141.00* 0.075) + ((2666.68 - 1412.00) * 0.09) + ((400.03 - 2666.68) * 0.12) + ((salarioBruto - 4000.03) * 0.14);
        } else {
            inss = 908.86;
        }

        double baseCalculo = salarioBruto - inss;
        double irpf;

        if (baseCalculo <= 2259.20) {
            irpf = 0.0;
        } else if (baseCalculo <= 2826.65) {
            irpf = (baseCalculo * 0.075) - 169.44;
        } else if (baseCalculo <= 3751.05) {
            irpf = (baseCalculo * 0.15) - 381.44;
        } else if (baseCalculo <= 4664.68) {
            irpf = (baseCalculo * 0.225) - 662.77;
        }else {
            irpf = (baseCalculo * 0.275) - 896.00;
        }

        double salarioLiquido = salarioBruto - inss - irpf;
        double valorHoraBruta = salarioBruto / HORAS_MES;
        double valorHoraLiquida = salarioLiquido / HORAS_MES;

        System.out.println("Salário Bruto: R$" + salarioBruto);
        System.out.println("Desconto INSS: R$ " + inss);
        System.out.println("Desconto IRPF: R$ " + irpf);
        System.out.println("Salário liquido R$ " + salarioLiquido);
        System.out.println("Valor hora (bruto): R$ " + valorHoraBruta);
        System.out.println("Valor hora (líquida): R$ " + valorHoraLiquida);

        sc.close();
    }
}
