package abstracts;

public abstract class MediaElement {

    // attributes
    protected String title;

    // default constructor
    public MediaElement() {
    }

    // constructor
    public MediaElement(String title) {
        this.title = title;
    }

    // methods
    public void loadMedia() {
        System.out.println("Media Element is loading...");
        System.out.println("Media Element loaded.");
    }
}
