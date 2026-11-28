public class Circulo
 {

    private double raio;
    private Ponto2D centro;

    // Construtor padrão
    public Circulo() {
        this.raio = 1;
        this.centro = new Ponto2D();
    }

    // Construtor com raio
    public Circulo(double raio) {
        this.raio = raio;
        this.centro = new Ponto2D();
    }

    // Construtor com raio e centro
    public Circulo(double raio, Ponto2D centro) {
        this.raio = raio;
        this.centro = centro.clone();
    }

    // Consultar o raio
    public double getRaio() {
        return raio;
    }

    // Modificar o raio
    public void setRaio(double raio) {
        this.raio = raio;
    }

    // Consultar o centro
    public Ponto2D getCentro() {
        return centro.clone();
    }

    // Aumentar o raio
    public void inflar(double valor) {
        if (valor > 0) {
            raio += valor;
        }
    }

    // Diminuir o raio
    public void desinflar(double valor) {
        if (valor > 0 && raio - valor > 0) {
            raio -= valor;
        }
    }

    // Mover o círculo por coordenadas
    public void mover(double dx, double dy) {
        centro.mover(dx, dy);
    }

    // Mover o círculo usando outro ponto
    public void mover(Ponto2D ponto) {
        centro.mover(ponto);
    }

    // Calcular área
    public double calcularArea() {
        return Math.PI * raio * raio;
    }

    @Override
    public String toString() {
        return "Circulo: raio = " + raio
                + ", centro = " + centro;
    }
}


