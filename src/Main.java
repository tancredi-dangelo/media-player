import abstracts.MediaElement;
import media_types.*;

import java.util.Scanner;


void main() {

    // initialize scanner
    Scanner scanner = new Scanner(System.in);

    // initialize media array
    MediaElement[] mediaArray = new MediaElement[5];
    System.out.println("--------------------------------------------------------------------------------------------------");
    System.out.println("THIS UTILITY LETS YOU CREATE 5 MEDIA ELEMENTS (IMAGES, AUDIO AND VIDEOS) AND PRINT THEIR DETAILS");

    boolean exitForLoop = false;

    for (int i = 0; i < mediaArray.length; i++) {

        System.out.println("------------------------------------------------------------------------");
        System.out.println("CHOOSE: IMAGE (1), AUDIO (2) OR VIDEO (3). PRESS 0 (ZERO) TO EXIT.");
        System.out.println("------------------------------------------------------------------------");


        // loopingly ask for mediatype until valid answer

        String userInput;
        do {
            System.out.println("Element n. " + (i+1));
            System.out.print("Enter (1,2 or 3): ");
            userInput = scanner.next();

            if (userInput.equals("0")) {
                mediaArray = new MediaElement[5];
                System.out.println("ARRAY RESET AND EXITED.");
                exitForLoop = true;
                break;
            }

            if (!userInput.equals("1") && !userInput.equals("2") && !userInput.equals("3")) {
                System.out.println("Invalid input. Please enter 1, 2, 3, 0, or 00.");
            }

        } while (!userInput.equals("1") && !userInput.equals("2") && !userInput.equals("3"));

        if (exitForLoop) break;


        // ask for media type details

        switch (userInput) {

            case "1" -> {
                System.out.println("You chose IMAGE");
                System.out.println("Image Title: ");
                String imgTitle = scanner.next();

                System.out.println("Image Brightness (1-10): ");
                int imgBrightness = scanner.nextInt();

                Image newImage = new Image(imgTitle, imgBrightness);

                mediaArray[i] = newImage;
            }

            case "2" -> {
                System.out.println("You chose AUDIO");
                System.out.println("Audio Title: ");
                String audioTitle = scanner.next();

                System.out.println("Audio Volume (1-10): ");
                int audioVolume = scanner.nextInt();

                System.out.println("Audio Duration (1-10): ");
                int audioDuration = scanner.nextInt();

                Audio newAudio = new Audio(audioTitle, audioVolume, audioDuration);

                mediaArray[i] = newAudio;
            }

            case "3" -> {
                System.out.println("You chose VIDEO");
                System.out.println("Video Title: ");
                String videoTitle = scanner.next();

                System.out.println("Video Volume (1-10): ");
                int videoVolume = scanner.nextInt();

                System.out.println("Video Duration (1-10): ");
                int videoDuration = scanner.nextInt();

                System.out.println("Video Brightness (1-10): ");
                int videoBrightness = scanner.nextInt();

                Video newVideo = new Video(videoTitle, videoVolume, videoDuration, videoBrightness);

                mediaArray[i] = newVideo;
            }

        }

    }

    // --- Print results ---
    System.out.println("------------------------------------------------------------------------");
    System.out.println("MEDIA ARRAY IS COMPLETED. ENTER A NUMBER FROM 1 TO 5 TO ACCESS ITS ELEMENTS.");
    System.out.println("PRESS 0 (ZERO) TO EXIT.");
    System.out.println("------------------------------------------------------------------------");

    while (true) {
        System.out.print("Load a media element (1-5, or 0 to exit): ");
        int inputIndex = scanner.nextInt();

        if (inputIndex == 0) {
            System.out.println("EXITED.");
            break;
        }

        if (inputIndex < 1 || inputIndex > 5) {
            System.out.println("Invalid input. Please enter a number from 1 to 5.");
            continue;
        }

        if (mediaArray[inputIndex - 1] == null) {
            System.out.println("No element at position " + inputIndex + ".");
            continue;
        }

        mediaArray[inputIndex - 1].loadMedia();
    }

}
