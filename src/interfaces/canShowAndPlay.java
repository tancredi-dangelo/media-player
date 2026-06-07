package interfaces;

import java.util.Arrays;

public interface canShowAndPlay {

    // SHOW AND PLAY METHOD

    default void showAndPlay(String title, int duration, int volume, int brightness){

        // initialize array of chars with length "volume"
        char[] em = new char[volume];
        char[] a = new char[brightness];

        // assign "!" as value of each entry
        Arrays.fill(em, '!');
        Arrays.fill(a, '*');

        // turn array into string
        String ems = new String(em);
        String as = new String(a);

        // loop through duration and print title + string
        for (int i = 0; i < duration; i++) {
            System.out.println(
                    "Now playing: " + title
                    + ", Volume: " + ems
                    + ", Brightness: " + as);
        }
    }


    // VOLUME METHODS

    default void volumeUp(int volume) {
        if (volume < 10) {
            volume = volume + 1;
        } else {
            System.out.println("Maximum volume reached: " + volume);
        }
    }

    default void volumeDown(int volume) {
        if (volume != 0) {
            volume = volume - 1;
        } else {
            System.out.println("Minimum volume reached: " + volume);
        }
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
