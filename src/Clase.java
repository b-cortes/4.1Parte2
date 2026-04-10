import java.io.Serializable;

/**
 * Clase que representa la estructura geométrica de un Cilindro.
 * Permite almacenar sus dimensiones y calcular su área superficial y volumen.
 *
 * @author Tu Nombre (o Desarrollador)
 * @version 1.0
 * @since 1.0
 * @see java.lang.Math
 */
public class Clase implements Serializable {

    /**
     * @serial radio de la base del cilindro, se espera un valor positivo.
     */
    private int radio;

    /**
     * @serial altura del cilindro, se espera un valor positivo.
     */
    private int altura;

    /**
     * Constructor por defecto sin argumentos.
     * * @deprecated Uso no recomendado porque inicializa el cilindro con valores en cero.
     * Se recomienda usar {@link #Clase(int, int)} en su lugar.
     */
    @Deprecated
    public Clase() {
    }

    /**
     * Constructor con todos los argumentos para inicializar las dimensiones del cilindro.
     *
     * @param radio  El radio de la base del cilindro.
     * @param altura La altura del cilindro.
     * @throws IllegalArgumentException Si el radio o la altura proporcionados son menores a cero.
     */
    public Clase(int radio, int altura) {
        if (radio < 0 || altura < 0) {
            throw new IllegalArgumentException("El radio y la altura no pueden ser negativos.");
        }
        this.radio = radio;
        this.altura = altura;
    }

    /**
     * Obtiene el valor actual del radio del cilindro.
     *
     * @return El radio del cilindro.
     * @see #setRadio(int)
     */
    public int getRadio() {
        return radio;
    }

    /**
     * Establece un nuevo valor para el radio del cilindro.
     *
     * @param radio El nuevo radio a establecer.
     * @see #getRadio()
     */
    public void setRadio(int radio) {
        this.radio = radio;
    }

    /**
     * Obtiene el valor actual de la altura del cilindro.
     *
     * @return La altura del cilindro.
     * @see #setAltura(int)
     */
    public int getAltura() {
        return altura;
    }

    /**
     * Establece un nuevo valor para la altura del cilindro.
     *
     * @param altura La nueva altura a establecer.
     * @see #getAltura()
     */
    public void setAltura(int altura) {
        this.altura = altura;
    }

    /**
     * Calcula el área superficial total del cilindro utilizando su radio y altura.
     * Fórmula utilizada: 2 * PI * radio * (radio + altura).
     *
     * @return El área total del cilindro como un valor decimal doble.
     * @see java.lang.Math#PI
     */
    public double calcularArea() {
        return 2 * Math.PI * radio * (radio + altura);
    }

    /**
     * Calcula el volumen del cilindro utilizando su radio y altura.
     * Fórmula utilizada: PI * radio^2 * altura.
     *
     * @return El volumen del cilindro como un valor decimal doble.
     * @see java.lang.Math#pow(double, double)
     */
    public double calcularVolumen() {
        return Math.PI * Math.pow(radio, 2) * altura;
    }

    /**
     * Devuelve una representación en formato cadena (String) de los datos del cilindro.
     * Muestra el radio, la altura, la superficie y el volumen formateados.
     *
     * @return Una cadena de texto con los detalles técnicos y cálculos del cilindro.
     */
    @Override
    public String toString() {
        return String.format("CILINDRO\nradio: %d\naltura: %d\nsuperficie: %.2f\nvolumen: %.2f",
                radio, altura, calcularArea(), calcularVolumen());
    }
}
