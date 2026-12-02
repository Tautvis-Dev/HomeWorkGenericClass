package lt.vcd.Task2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ListTask {
    static void main() throws FileNotFoundException {
        Scanner fin = new Scanner(new File("temperaturos.txt"));
        int kiekTemp=fin.nextInt();
        List<Integer> temperaturos = new ArrayList<>(kiekTemp);

        for (int i = 0; i < kiekTemp; i++) {
            temperaturos.add(fin.nextInt());
        }

        int didziausia = temperaturos.get(0);
        for (int t : temperaturos) {
            if (t > didziausia) {
                didziausia = t;
            }
        }
        System.out.println("Didžiausia temperatūra: " + didziausia);

        int maziausia = temperaturos.get(0);
        for (int t : temperaturos) {
            if (t < maziausia) {
                maziausia = t;
            }
        }
        System.out.println("Mažiausia temperatūra: " + maziausia);

        int vidurkis = 0;
        for (int t : temperaturos) {
            vidurkis += t;
        }
        System.out.println("\nVidurkis: " + (double)vidurkis/temperaturos.size());
    }
}
