public class ExemploArray {

    public static void main(String[] args) {
        double nota[] = new double[4];
        nota[0] = 4.5;
        nota[1] = 7.8;
        nota[2] = 9.3;
        nota[3] = 6.0;

        for(int i=0; i<=3; i++) {
            System.out.println("Nota: " + nota[i]);
        }

        System.out.println(nota[4]);
    }

}