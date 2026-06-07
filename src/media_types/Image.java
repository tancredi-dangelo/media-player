package media_types;

import abstracts.MediaElement;
import interfaces.canShow;

public class Image extends MediaElement implements canShow {

    // attributes
    public int brightness;


    // default constructor
    public Image() {
        super();
    }


    // constructor
    public Image(String title, int brightness) {
        super(title);
        this.brightness = brightness;
    }


    // methods

    @Override
    public void loadMedia() {
        System.out.println("----------------------------------------------------------------------------------------------");
        System.out.println("Image is loading...");
        System.out.println("Image loaded and ready to play.");
        show(this.title, this.brightness);
        System.out.println("----------------------------------------------------------------------------------------------");
    }


}
