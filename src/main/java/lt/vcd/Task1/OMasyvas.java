package lt.vcd.Task1;

import java.util.Arrays;

public class OMasyvas<T> {
    private T[] masyvas;

    public OMasyvas(int dydis) {
        this.masyvas = (T[]) new Object[dydis];
    }

    public void set(int index, T value) throws Exception {
        if (index < 0 || index >= masyvas.length) {
            throw new Exception("Error description");
        } else {
            masyvas[index] = value;
        }
    }

    public T get(int index) throws Exception  {
        if (index < 0 || index >= masyvas.length) {
            throw new Exception("Error description");
        } else {
            return masyvas[index];
        }
    }

    @Override
    public String toString() {
        String tekstas = "[";

        for (int i = 0; i < masyvas.length; i++) {
            if (i > 0) tekstas += ", ";
            tekstas += i + "=>" + "\"" + masyvas[i] + "\"";
        }

        return tekstas + "]";
    }
}
