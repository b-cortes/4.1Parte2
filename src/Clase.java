public class Clase {
    private int radio;
    private int altura;

    // Constructor sin argumentos (equivale a @NoArgsConstructor)


    public Clase() {
    }

    // Constructor con todos los argumentos (equivale a @AllArgsConstructor)
    public Clase(int radio, int altura) {
        this.radio = radio;
        this.altura = altura;
    }

    // Métodos Getter y Setter (equivalen a @Getter y @Setter)
    public int getRadio() {
        return radio;
    }

    public void setRadio(int radio) {
        this.radio = radio;
    }

    public int getAltura() {
        return altura;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    // Métodos de lógica de negocio
    public double calcularArea() {
        return 2 * Math.PI * radio * (radio + altura);
    }

    public double calcularVolumen() {
        return Math.PI * Math.pow(radio, 2) * altura;
    }

    // Método toString personalizado
    @Override
    public String toString() {
        return String.format("CILINDRO\nradio: %d\naltura: %d\nsuperficie: %.2f\nvolumen: %.2f",
                radio, altura, calcularArea(), calcularVolumen());
    }
}
