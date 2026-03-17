package br.com.fiapride.model;

public class Veiculo {
    private String motorista; 
    private String placa;     
    private double gas;      

    public void adicionar(double valor) {
        if (valor > 0) {
            this.gas += valor;
        }
    }

    public void gasta(double valor) {
        if (valor > 0 && this.gas >= valor) {
            this.gas -= valor;
        }
    }

    public String getMotorista() { return motorista; }
    public void setMotorista(String motorista) { this.motorista = motorista; }
    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }
    public double getGas() { return gas; }
}