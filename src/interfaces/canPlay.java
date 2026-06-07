package interfaces;

import java.util.Arrays;

public interface canPlay {

    // PLAY METHOD

    default void play(String title, int duration, int volume){

        // initialize array of chars with length "volume"
        char[] em = new char[volume];

        // assign "!" as value of each entry
        Arrays.fill(em, '!');

        // turn array into string
        String ems = new String(em);

        // loop through duration and print title + string
        for (int i = 0; i < duration; i++) {
            System.out.println("Now playing: " + title + ", Volume: " + ems);
        }
    };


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

}
