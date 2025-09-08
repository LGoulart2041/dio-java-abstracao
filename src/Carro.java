public class Carro {
    private boolean ligado;
    private int marchaAtual;
    private int velocidadeAtual;
    private final int VELOCIDADE_MAX = 120;
    private final int VELOCIDADE_MIN = 0;

    public Carro() {
        this.velocidadeAtual = 0;
        this.marchaAtual = 0;
        this.ligado = false;
    }

    public boolean ligado() {
        return ligado;
    }

    public int getMarchaAtual() {
        return marchaAtual;
    }

    public int getVelocidadeAtual() {
        return velocidadeAtual;
    }

    public void ligarCarro(){
        if(!ligado) {
            ligado = true;
            System.out.println("O carro foi ligado");
        } else {
            System.out.println("O carro já está ligado!");
        }
    }

    public void desligarCarro() throws Exception {
        if(estaLigado() && marchaAtual == 0 && velocidadeAtual == 0) {
            ligado = false;
            System.out.println("O carro foi desligado");
        } else {
            System.out.println("Não é possível desligar o carro (precisa estar parado e em ponto morto).");
        }
    }

    public void acelerar() throws Exception {
        if(!estaLigado()) {
            System.out.println("O carro precisa estar ligado para acelerar!");
            return;
        }

        if(marchaAtual == 0) {
            System.out.println("O carro não pode estar no ponto morto para acelerar!");
            return;
        }

        if(velocidadeAtual < VELOCIDADE_MAX) {
            int novaVelocidade = velocidadeAtual + 1;
            if(validaVelocidadeParaMarcha(novaVelocidade, marchaAtual)){
                velocidadeAtual = novaVelocidade;
                System.out.printf("Velocidade atual: %d km/h\n", velocidadeAtual);
            } else {
                System.out.printf("Troque de marcha para acelerar além de %d km/h", velocidadeAtual);
            }
        } else {
            System.out.println("Velocidade máxima atingida (120 km/h");
        }


    }

    public void reduzir() {
        if(!estaLigado()) return;

        if(velocidadeAtual > VELOCIDADE_MIN){
            velocidadeAtual--;
            System.out.printf("Velocidade atual: %d km/h\n", velocidadeAtual);
        } else {
            System.out.println("O carro já está parado.");
        }
    }

    public void virar(String direcao){
        if (!estaLigado()) return;

        String capitalize = direcao.toUpperCase();

        if(velocidadeAtual >= 1 && velocidadeAtual <= 40) {
            System.out.printf("Virando para a direção %s ...", capitalize);
        } else {
            System.out.println("Não é possível virar nessa velocidade! (precisa estar entre 1 km/h a 40 km/h");
        }

    }

    private boolean estaLigado() {
        if(!ligado) {
            System.out.println("O carro está desligado!");
            return false;
        }
        return true;
    }

    public void trocarMarcha(int novaMarcha){
        if(!estaLigado()) return;

        if(novaMarcha < 0 || novaMarcha > 6){
            System.out.println("Marcha inválida!");
            return;
        }

        if(Math.abs(novaMarcha - marchaAtual) != 1){
            System.out.println("Não é permitido pularmarchas!");
            return;
        }

        if(!validaVelocidadeParaMarcha(velocidadeAtual, novaMarcha)) {
            System.out.printf("A velocidade atual (%d km/h) não é compatível com a marcha %d%n!", velocidadeAtual, marchaAtual);
            return;
        }

        marchaAtual = novaMarcha;
        System.out.printf("Marcha atual: %d%n", marchaAtual);
    }

    public void verificarVelocidade() {
        System.out.printf("Velocidade atual: %s km/h", velocidadeAtual);
    }

    /*              REGRAS DE NEGÓCIO           */

    public boolean validaVelocidadeParaMarcha(int velocidadeAtual, int marchaAtual){
        switch(marchaAtual) {
            case 0: return velocidadeAtual == 0;
            case 1: return velocidadeAtual >= 0 && velocidadeAtual <= 20;
            case 2: return velocidadeAtual >= 21 && velocidadeAtual <= 40;
            case 3: return velocidadeAtual >= 41 && velocidadeAtual <= 60;
            case 4: return velocidadeAtual >= 61 && velocidadeAtual <= 80;
            case 5: return velocidadeAtual >= 81 && velocidadeAtual <= 100;
            case 6: return velocidadeAtual >= 101 && velocidadeAtual <= 120;
            default: return false;
        }
    }
}
