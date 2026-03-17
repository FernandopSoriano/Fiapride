package br.com.fiapride.main;

import br.com.fiapride.model.Veiculo;

public class Principal {
    public static void main(String[] args) {
        Veiculo v1 = new Veiculo();

        v1.setMotorista("Carlos");
        v1.setPlaca("ABC-1234");
        
        v1.adicionar(50);
        v1.gasta(10);

        System.out.println("Dono: " + v1.getMotorista());
        System.out.println("Placa: " + v1.getPlaca());
        System.out.println("Gasolina: " + v1.getGas());
    }
}