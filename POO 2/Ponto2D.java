public class Ponto2D {

        private double x;
        private double y;

        // Construtor padrão
        public Ponto2D() {
            this.x = 0;
            this.y = 0;
        }

        // Construtor com duas coordenadas
        public Ponto2D(double x, double y) {
            this.x = x;
            this.y = y;
        }

        // Construtor de cópia
        public Ponto2D(Ponto2D outro) {
            this.x = outro.x;
            this.y = outro.y;
        }

        // Getters
        public double getX() {
            return x;
        }

        public double getY() {
            return y;
        }

        // Setters
        public void setX(double x) {
            this.x = x;
        }

        public void setY(double y) {
            this.y = y;
        }

        // Mover o ponto usando coordenadas
        public void mover(double dx, double dy) {
            this.x += dx;
            this.y += dy;
        }

        // Mover usando outro ponto
        public void mover(Ponto2D outro) {
            this.x += outro.x;
            this.y += outro.y;
        }

        // Calcular distância entre dois pontos
        public double distancia(Ponto2D outro) {
            double dx = this.x - outro.x;
            double dy = this.y - outro.y;

            return Math.sqrt(dx * dx + dy * dy);
        }

        // Representação do ponto
        @Override
        public String toString() {
            return "(" + x + ", " + y + ")";
        }

        // Criar uma cópia do ponto
        @Override
        public Ponto2D clone() {
            return new Ponto2D(this);
        }
    }


