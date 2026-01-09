package application;

public class TaxPayer {

    private double salario;
    private double servicos;
    private double ganhoCapital;
    private double gastosMedicos;
    private double gastosEducacionais;

    public TaxPayer(double salario, double servicos, double ganhoCapital,
                    double gastosMedicos, double gastosEducacionais) {
        this.salario = salario;
        this.servicos = servicos;
        this.ganhoCapital = ganhoCapital;
        this.gastosMedicos = gastosMedicos;
        this.gastosEducacionais = gastosEducacionais;
    }

   
    public double impostoSobreSalario() {
        double rendaMensal = salario / 12.0;
        if (rendaMensal < 3000.0) {
            return 0.0;
        } else if (rendaMensal < 5000.0) {
            return salario * 0.10;
        } else {
            return salario * 0.20;
        }
    }

   
    public double impostoSobreServicos() {
        return servicos * 0.15;
    }

    
    public double impostoSobreGC() {
        return ganhoCapital * 0.20;
    }


    public double impostoBrutoTotal() {
        return impostoSobreSalario()
             + impostoSobreServicos()
             + impostoSobreGC();
    }


    public double abatimento() {
        double gastosDedutiveis = gastosMedicos + gastosEducacionais;
        double maximoDedutivel = impostoBrutoTotal() * 0.30;

        return Math.min(gastosDedutiveis, maximoDedutivel);
    }

   
    public double impostoLiquido() {
        return impostoBrutoTotal() - abatimento();
    }
}
