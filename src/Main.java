public class Main {
    public static void main(String[] args) {
        Clase cilindro1 = new Clase();
        cilindro1.setAltura(10);
        cilindro1.setRadio(2);
        System.out.println(cilindro1);
        Clase cilindro2 = new Clase(5, 7);
        System.out.println(cilindro2);
    }
}
