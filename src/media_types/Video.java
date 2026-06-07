package media_types;

import abstracts.MediaElement;
import interfaces.canShowAndPlay;


public class Video extends MediaElement implements canShowAndPlay {

    // attributes
    public int volume;
    public int duration;
    public int brightness;


    // default constructor
    public Video() {
        super();
    }


    // constructor
    public Video(String title, int volume, int duration, int brightness) {
        super(title);
        this.volume = volume;
        this.duration = duration;
        this.brightness = brightness;
    }


    // methods
    @Override
    public void loadMedia() {
        System.out.println("----------------------------------------------------------------------------------------------");
        System.out.println("Video is loading...");
        System.out.println("Video loaded and ready to play.");
        showAndPlay(this.title, this.duration, this.volume, this.brightness);
        System.out.println("----------------------------------------------------------------------------------------------");
    }


}
