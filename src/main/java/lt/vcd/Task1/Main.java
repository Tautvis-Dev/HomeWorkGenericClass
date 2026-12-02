package lt.vcd.Task1;

public class Main {
    static void main() throws Exception {
        OMasyvas<Integer> skaiciai = new OMasyvas<>(2);

        skaiciai.set(0, 7);
        skaiciai.set(1, 23);

        System.out.println(skaiciai);

        OMasyvas<String> tekstas = new OMasyvas<>(3);
        tekstas.set(0, "Bebras");
        tekstas.set(1, "Barsukas");
        tekstas.set(2, "Vilkas");

        System.out.println(tekstas);

    }
}
