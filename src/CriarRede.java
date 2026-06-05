import java.util.Random;

public class CriarRede {

    Random aleatorio = new Random();

    // estrela
    public void redeEstrela(Rede rede, int totalPcs) {

        int switchCentral = 0;

        int roteador = totalPcs + 1;

        int servidor = totalPcs + 2;

        int banco = totalPcs + 3;

        rede.setNome(switchCentral, "Switch Central");

        rede.setNome(roteador, "Roteador");

        rede.setNome(servidor, "Servidor");

        rede.setNome(banco, "Banco Dados");

        rede.setServidor(servidor);

        rede.setBancoDados(banco);

        for (int pc = 1; pc <= totalPcs; pc++) {

            rede.setNome(pc, "PC " + pc);

            rede.addConexao(switchCentral, pc);
        }

        rede.addConexao(switchCentral, roteador);

        rede.addConexao(roteador, servidor);

        rede.addConexao(servidor, banco);

        int pcInicial = aleatorio.nextInt(totalPcs) + 1;
        rede.setPcInicial(pcInicial);
    }

    // malha
    public void redeMalha(Rede rede, int totalPcs) {

        int switchCentral = 0;
        int roteador = totalPcs + 1;
        int servidor = totalPcs + 2;
        int banco = totalPcs + 3;

        rede.setNome(switchCentral, "Switch Central");
        rede.setNome(roteador, "Roteador");
        rede.setNome(servidor, "Servidor");
        rede.setNome(banco, "Banco Dados");
        rede.setServidor(servidor);
        rede.setBancoDados(banco);

        for (int pc = 1; pc <= totalPcs; pc++) {
            rede.setNome(pc, "PC " + pc);
        }

        for (int pc = 1; pc < totalPcs; pc++) {
            rede.addConexao(pc, pc + 1);
        }

        rede.addConexao(totalPcs, 1);
        rede.addConexao(switchCentral, 1);
        rede.addConexao(switchCentral, roteador);
        rede.addConexao(roteador, servidor);

        rede.addConexao(servidor, banco);

        int pcInicial = aleatorio.nextInt(totalPcs) + 1;

        rede.setPcInicial(pcInicial);
    }
}