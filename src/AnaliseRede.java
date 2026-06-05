import javax.swing.*;

public class AnaliseRede {

    public void analisar(Rede network, int passos, boolean ciclo, JTextArea area) {

        area.append("\nAnálise Rede\n" + "____________________________________________________________________");

        // velocidade
        if (passos <= 10) {
            area.append("\nPropagação Muito Rápida\n");
            area.append("Rede Centralizada\n");
        } else {
            area.append("\nPropagação Lenta\n");
            area.append("Vírus percorreu varios caminhos\n");
        }

        // ciclos
        if (ciclo) {
            area.append("\nRede possui ciclos\n");
            area.append("Existem caminhos alternativos\n");
        } else {
            area.append("\nRede sem ciclos\n");
            area.append("Caminhos únicos\n");
        }
        area.append("\nServidor conectado ao banco\n");
        area.append("Falha servidor pode atingir banco\n");
    }
}
