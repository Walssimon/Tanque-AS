package roboTanque;

public class RoboTanque implements Posicao,Cor,Canhao {
    private int X,Y;
    private CoresRGB corTanque, corCanhao;

    public RoboTanque() {
    }

    public RoboTanque(int x, int y, CoresRGB corTanque, CoresRGB corCanhao) {
        X = x;
        Y = y;
        this.corTanque = corTanque;
        this.corCanhao = corCanhao;
    }



    @Override
    public void atirar(long cadencia) {
        for(int i = 1; i < 5; i++){
            System.out.println("Atirando...");
            esperar(cadencia * 1000);

        }
    }

    @Override
    public void atirar() {
        for(int i = 1; i < 5; i++){
            System.out.println("Atirando...");

        }
    }

    @Override
    public void atribCorTanque(CoresRGB corTanque) {
        this.corTanque = corTanque;
    }

    @Override
    public void atribCorCanhao(CoresRGB corCanhao) {
        this.corCanhao = corCanhao;
    }

    @Override
    public CoresRGB retCorTanque() {
        return corTanque;
    }

    @Override
    public CoresRGB retCorCanhao() {
        return corCanhao;
    }

    @Override
    public void moveLeste() {
        X++;
    }

    @Override
    public void moveOeste() {
        X--;
    }

    @Override
    public void MoveSul() {
        Y--;
    }

    @Override
    public void moveNorte() {
        Y++;
    }

    @Override
    public int retPosicaoY() {
        return Y;
    }

    @Override
    public int retPosicaoX() {
        return X;
    }

    @Override
    public String toString() {
        return "RoboTanque{" +
                "X= " + X +
                ", Y= " + Y +
                ", corTanque= " + corTanque +
                ", corCanhao= " + corCanhao +
                '}';
    }

    private void esperar(long tempo){
        try {
            if ( tempo > 5000){
                throw new IllegalArgumentException("Valor Invalido");
            }
            Thread.sleep(tempo);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }

}
