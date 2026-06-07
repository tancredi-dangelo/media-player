package media_types;

import abstracts.MediaElement;
import interfaces.canPlay;

public class Audio extends MediaElement implements canPlay {

    // attributes
    public int volume;
    public int duration;


    // default constructor
    public Audio() {
        super();
    }


    // constructor
    public Audio(String title, int volume, int duration) {
        super(title);
        this.volume = volume;
        this.duration = duration;
    }


    // methods
    @Override
    public void loadMedia() {
        System.out.println("----------------------------------------------------------------------------------------------");
        System.out.println("Audio is loading...");
        System.out.println("Audio loaded and ready to play.");
        play(this.title, this.duration, this.volume);
        System.out.println("----------------------------------------------------------------------------------------------");
    }


}
