package interfaces;

import java.util.Arrays;

public interface canShow {

    // SHOW METHOD

    default void show(String title, int brightness) {

        // initialize array of chars with length "volume"
        char[] a = new char[brightness];

        // assign "!" as value of each entry
        Arrays.fill(a, '*');

        // turn array into string
        String as = new String(a);

        System.out.println("Showing: " + title + ", Brightness: " + as);
    }


    // BRIGHTNESS METHODS

    default void brightnessUp(int brightness) {
        if (brightness < 10) {
            brightness = brightness + 1;
        } else {
            System.out.println("Maximum brightness reached: " + brightness);
        }

    }

    default void brightnessDown(int brightness) {
        if (brightness != 0) {
            brightness = brightness - 1;
        } else {
            System.out.println("Minimum volume reached: " + brightness);
        }
    }

}
