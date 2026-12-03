package bai9;

public class AudioPlayer implements AudioPlayable {

    @Override
    public void playAudio(String file) {
        System.out.println("Playing audio: " + file);
    }
}