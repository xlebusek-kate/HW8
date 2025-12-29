import java.lang.reflect.Array;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // Задание номер 1
        System.out.println("Задание номер 1... ");
        int[] arrayInt = new int[]{1, 2, 3};
        float[] arrayFloat = {1.57f, 7.654f, 9.986f};
        int[] arrayRandom = {12, 34, 56, 78, 90, 123, 456, 789};

        // Задание номер 2
        System.out.println("Задание номер 2 ");
        for (byte i = 0; i < arrayInt.length; i++) {
            if (i == arrayInt.length - 1) {
                System.out.println(arrayInt[i] + "  ");
            } else {
                System.out.print(arrayInt[i] + ",");
            }
        }
        for (byte i = 0; i < arrayFloat.length; i++) {
            if (i == arrayFloat.length - 1) {
                System.out.println(arrayFloat[i] + "  ");
            } else {
                System.out.print(arrayFloat[i] + ",");
            }
        }
        for (byte i = 0; i < arrayRandom.length; i++) {
            if (i == arrayRandom.length - 1) {
                System.out.println(arrayRandom[i] + "  ");
            } else {
                System.out.print(arrayRandom[i] + ",");
            }
        }

        // Задание номер 3
        System.out.println("Задание номер 3 ");
        for (int i = arrayInt.length - 1; i >= 0; i--) {
            if (i == 0) {
                System.out.println(arrayInt[i] + "  ");
            } else {
                System.out.print(arrayInt[i] + ",");
            }
        }
        for (int i = arrayFloat.length - 1; i >= 0; i--) {
            if (i == 0) {
                System.out.println(arrayFloat[i] + "  ");
            } else {
                System.out.print(arrayFloat[i] + ",");
            }
        }
        for (int i = arrayRandom.length - 1; i >= 0; i--) {
            if (i == 0) {
                System.out.println(arrayRandom[i] + "  ");
            } else {
                System.out.print(arrayRandom[i] + ",");
            }
        }

        // Задание номер 4
        System.out.println("Задание номер 4 ");
        System.out.println("Было: "+ Arrays.toString(arrayInt));
        for (byte i = 0; i <= arrayInt.length-1; i++) {
            if (arrayInt[i] % 2 == 1) {
                arrayInt[i]++;
            }

        }
        System.out.println("Стало: "+ Arrays.toString(arrayInt));
    }
}